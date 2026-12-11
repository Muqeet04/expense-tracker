package com.muqueet.expensetracker;
import java.util.Locale; import java.util.regex.*;
/** Conservative, offline parser for transaction-shaped bank and wallet alerts. */
public final class Parser {
 public enum Direction { INCOME, EXPENSE }
 public static final class Parsed { public final Direction direction; public final long minor; public final String currency; Parsed(Direction d,long m,String c){direction=d;minor=m;currency=c;} }
 private static final Pattern AMOUNT=Pattern.compile("(?i)(?:PKR|Rs\\.?|₨)\\s*([0-9][0-9,]*(?:\\.[0-9]{1,2})?)|([0-9][0-9,]*(?:\\.[0-9]{1,2})?)\\s*(?:PKR|Rs\\.?|₨)");
 public static Parsed parse(String raw) {
  if(raw==null||raw.length()>1200)return null; String s=raw.toLowerCase(Locale.ROOT);
  if(s.matches("(?s).*\\b(otp|one[- ]time password|verification code|login code|authentication code)\\b.*"))return null;
  boolean in=s.matches("(?s).*\\b(credited|received|deposit|refund|cashback|transferred to you)\\b.*");
  boolean out=s.matches("(?s).*\\b(debited|spent|purchase|withdrawn|payment sent|transferred from)\\b.*"); if(in==out)return null;
  Matcher m=AMOUNT.matcher(raw); long amt=-1; while(m.find()) { String group=m.group(1)!=null?m.group(1):m.group(2); int before=Math.max(0,m.start()-40); String context=raw.substring(before,m.start()).toLowerCase(Locale.ROOT); if(context.matches("(?s).*\\b(balance|available|remaining|limit)\\s*[:=-]?\\s*$"))continue; try{long v=new java.math.BigDecimal(group.replace(",","")).movePointRight(2).longValueExact();if(v>0){amt=v;break;}}catch(Exception ignored){} }
  return amt>0?new Parsed(in?Direction.INCOME:Direction.EXPENSE,amt,"PKR"):null;
 }
 public static boolean looksTransactionShaped(String raw){if(raw==null||raw.length()>1200)return false;String s=raw.toLowerCase(Locale.ROOT);if(s.matches("(?s).*\\b(otp|one[- ]time password|verification code|login code|authentication code)\\b.*"))return false;return s.matches("(?s).*\\b(credited|received|deposit|refund|cashback|debited|spent|purchase|withdrawn|payment sent|transferred)\\b.*");}
 private Parser(){}
}
