// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.crypto;

/**
 * Exception thrown by a stateful signature algorithm when the private key counter is exhausted.
 */
public class ExhaustedPrivateKeyException
    extends IllegalStateException
{
    public ExhaustedPrivateKeyException(String msg)
    {
        super(msg);
    }
}
