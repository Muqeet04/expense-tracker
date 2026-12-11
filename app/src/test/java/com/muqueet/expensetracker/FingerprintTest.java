package com.muqueet.expensetracker;
import org.junit.Test; import static org.junit.Assert.*;
/** Fallback policy: only a repeated explicit reference identifies a cross-source duplicate. */
public class FingerprintTest {
 static String fingerprint(String transactionRef){return transactionRef==null||transactionRef.isEmpty()?null:"ref:"+transactionRef.trim().toLowerCase();}
 @Test public void sameReferenceIsDuplicate(){assertEquals(fingerprint("TXN-A104"),fingerprint(" txn-a104 "));}
 @Test public void sameAmountAloneIsNotDuplicate(){assertNull(fingerprint(null));assertNull(fingerprint(""));}
 @Test public void separateReferencesRemainSeparate(){assertNotEquals(fingerprint("TXN-A104"),fingerprint("TXN-A105"));}
}
