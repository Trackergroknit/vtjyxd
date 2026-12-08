// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.tls;

import java.io.IOException;

public interface TlsCloseable
{
    public void close() throws IOException;
}
