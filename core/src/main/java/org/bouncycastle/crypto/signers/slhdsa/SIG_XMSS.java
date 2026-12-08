// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.crypto.signers.slhdsa;

class SIG_XMSS
{
    final byte[] sig;
    final byte[][] auth;

    public SIG_XMSS(byte[] sig, byte[][] auth)
    {
        this.sig = sig;
        this.auth = auth;
    }

    public byte[] getWOTSSig()
    {
        return sig;
    }

    public byte[][] getXMSSAUTH()
    {
        return auth;
    }
}
