package com.muqueet.expensetracker;
import android.content.Context; import android.content.SharedPreferences; import org.json.JSONArray; import org.json.JSONObject; import java.util.UUID;
/** Local-only transaction and review store. */
public final class Store {
 static SharedPreferences p(Context c){return c.getSharedPreferences("local_records",0);}
 static JSONArray rows(Context c,String k){try{return new JSONArray(p(c).getString(k,"[]"));}catch(Exception e){return new JSONArray();}}
 static void save(Context c,String k,JSONArray a){p(c).edit().putString(k,a.toString()).apply();}
 static boolean seen(Context c,String key){if(key==null||key.isEmpty())return false;JSONArray a=rows(c,"fingerprints");for(int i=0;i<a.length();i++)if(key.equals(a.optString(i)))return true;a.put(key);while(a.length()>150){JSONArray b=new JSONArray();for(int j=1;j<a.length();j++)b.put(a.opt(j));a=b;}save(c,"fingerprints",a);return false;}
 static String fingerprint(String body,String fallback){java.util.regex.Matcher m=java.util.regex.Pattern.compile("(?i)\\b(?:ref(?:erence)?|txn|transaction id)\\s*[:#-]?\\s*([a-z0-9-]{4,})").matcher(body);if(m.find())return "ref:"+m.group(1).toLowerCase(java.util.Locale.ROOT);String normalized=body==null?"":body.toLowerCase(java.util.Locale.ROOT).replaceAll("\\s+"," ").trim();if(normalized.isEmpty())return fallback;try{byte[] hash=java.security.MessageDigest.getInstance("SHA-256").digest(normalized.getBytes(java.nio.charset.StandardCharsets.UTF_8));StringBuilder hex=new StringBuilder("body:");for(byte b:hash)hex.append(String.format(java.util.Locale.ROOT,"%02x",b));return hex.toString();}catch(Exception e){return fallback;}}
 static void add(Context c,Parser.Parsed x,String source,String note,boolean review){add(c,x,source,note,review,"Uncategorized");}
 static void add(Context c,Parser.Parsed x,String source,String note,boolean review,String category){try{JSONArray a=rows(c,review?"review":"transactions");JSONObject o=new JSONObject();o.put("id",UUID.randomUUID().toString());o.put("direction",x==null?"":x.direction.name());o.put("minor",x==null?0:x.minor);o.put("source",source);o.put("note",note==null?"":note);o.put("category",category==null?"Uncategorized":category);o.put("time",System.currentTimeMillis());a.put(o);save(c,review?"review":"transactions",a);}catch(Exception ignored){}}
 static void clear(Context c){p(c).edit().clear().apply();} private Store(){}
}
