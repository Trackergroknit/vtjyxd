// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.oer.test;

import org.bouncycastle.asn1.ASN1Encodable;

public interface Populate
{
    boolean isFinished(int tick);
    ASN1Encodable populate(int tick, ASN1Encodable[] priorValues);
}
