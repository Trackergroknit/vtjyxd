// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.pqc.legacy.sphincsplus;

class PK
{
    final byte[] seed;
    final byte[] root;

    PK(byte[] seed, byte[] root)
    {
        this.seed = seed;
        this.root = root;
    }
}
