// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.cert.path;

public class CertPathValidationException
    extends Exception
{
    private final Exception cause;

    public CertPathValidationException(String msg)
    {
        this(msg, null);
    }

    public CertPathValidationException(String msg, Exception cause)
    {
        super(msg);

        this.cause = cause;
    }

    public Throwable getCause()
    {
        return cause;
    }
}
