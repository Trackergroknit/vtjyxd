// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.mime;

import java.io.IOException;
import java.io.InputStream;

public interface MimeContext
{
    InputStream applyContext(Headers headers, InputStream contentStream)
        throws IOException;
}
