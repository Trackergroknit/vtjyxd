// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.openpgp;

public class PGPSignatureException
        extends PGPException
{
    public PGPSignatureException(String message)
    {
        super(message);
    }

    public PGPSignatureException(String message, Exception cause)
    {
        super(message, cause);
    }
}
