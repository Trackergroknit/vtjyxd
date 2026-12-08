// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.mime;

import java.io.IOException;

public interface MimeMultipartContext
    extends MimeContext
{
    public MimeContext createContext(int partNo)
        throws IOException;
}
