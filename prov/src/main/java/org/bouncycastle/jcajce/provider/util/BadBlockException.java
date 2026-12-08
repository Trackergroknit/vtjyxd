// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.jcajce.provider.util;

import javax.crypto.BadPaddingException;

public class BadBlockException
    extends BadPaddingException
{
    private final Throwable cause;

    public BadBlockException(String msg, Throwable cause)
    {
        super(msg);

        this.cause = cause;
    }

    public Throwable getCause()
    {
        return cause;
    }
}
