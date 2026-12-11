package com.muqueet.expensetracker;
import org.junit.Test; import static org.junit.Assert.*;
public class ParserTest {
 @Test public void parsesIncoming(){Parser.Parsed p=Parser.parse("Demo Wallet: PKR 1,250.50 credited to your wallet");assertNotNull(p);assertEquals(Parser.Direction.INCOME,p.direction);assertEquals(125050,p.minor);}
 @Test public void parsesOutgoing(){Parser.Parsed p=Parser.parse("Demo Bank: Rs. 300.00 debited. Available balance: Rs. 9,700.00");assertNotNull(p);assertEquals(Parser.Direction.EXPENSE,p.direction);assertEquals(30000,p.minor);}
 @Test public void rejectsOtpEvenWithAmount(){assertNull(Parser.parse("Your verification code is 123456. OTP 123456"));}
 @Test public void rejectsUnrelated(){assertNull(Parser.parse("Your account balance is PKR 9000"));assertNull(Parser.parse("Welcome to Demo Bank"));}
 @Test public void rejectsAmbiguousDirection(){assertNull(Parser.parse("PKR 500 credited and debited"));}
}
