package com.muqueet.expensetracker;
import org.junit.Test; import static org.junit.Assert.*;
/** Fallback policy: only a repeated explicit reference identifies a cross-source duplicate. */
public class FingerprintTest {
 @Test public void sameReferenceIsDuplicateAcrossSources(){assertEquals(Store.fingerprint("Demo Wallet PKR 200 credited Ref: TXN-A104","sms"),Store.fingerprint("Demo Wallet PKR 200 credited Reference: txn-a104","wallet.app"));}
 @Test public void sameAmountAloneDoesNotCollapseSeparateTransactions(){assertNotEquals(Store.fingerprint("Cafe PKR 200 credited","sms:alert-1"),Store.fingerprint("Bookshop PKR 200 credited","wallet:alert-2"));}
 @Test public void identicalAlertBodyAcrossSourcesIsDuplicate(){assertEquals(Store.fingerprint("Cafe purchase PKR 200.00 debited","sms:sender"),Store.fingerprint("Cafe purchase PKR 200.00 debited","wallet:package"));}
 @Test public void separateReferencesRemainSeparate(){assertNotEquals(Store.fingerprint("Ref: TXN-A104","sms"),Store.fingerprint("Ref: TXN-A105","wallet"));}
}
