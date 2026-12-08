// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.jce.provider;

public class PKIXNameConstraintValidatorException
    extends Exception
{
    private Throwable cause;

    public PKIXNameConstraintValidatorException(String msg)
    {
        super(msg);
    }

    public PKIXNameConstraintValidatorException(String msg, Throwable e)
    {
        super(msg);

        this.cause = e;
    }

    public Throwable getCause()
    {
        return cause;
    }
}
