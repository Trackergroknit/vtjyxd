// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.tls;

import java.io.IOException;

public class TlsTimeoutException
    extends IOException
{
    public TlsTimeoutException(String message)
    {
        super(message);
    }
}
