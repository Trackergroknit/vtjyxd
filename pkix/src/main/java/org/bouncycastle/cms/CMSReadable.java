// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.cms;

import java.io.IOException;
import java.io.InputStream;

interface CMSReadable
{
    public InputStream getInputStream()
        throws IOException, CMSException;
}
