// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.crypto.modes.kgcm;

public interface KGCMMultiplier
{
    void init(long[] H);
    void multiplyH(long[] z);
}
