// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.tls.exception;

public class IllegalStateException
    extends java.lang.IllegalStateException
{
    final Throwable cause;

    public IllegalStateException(Throwable cause)
    {
        this.cause = cause;
    }

    public IllegalStateException(String message, Throwable cause)
    {
        super(message);
        this.cause = cause;
    }


    public IllegalStateException(String s)
    {
        super(s);
        this.cause = null;
    }

    public Throwable getCause()
    {
        return cause;
    }
}
