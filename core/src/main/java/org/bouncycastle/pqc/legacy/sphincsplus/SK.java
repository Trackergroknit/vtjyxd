// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.pqc.legacy.sphincsplus;

class SK
{
    final byte[] seed;
    final byte[] prf;

    SK(byte[] seed, byte[] prf)
    {
        this.seed = seed;
        this.prf = prf;
    }
}
