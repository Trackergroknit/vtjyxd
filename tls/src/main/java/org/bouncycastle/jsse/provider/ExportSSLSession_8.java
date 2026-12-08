// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.jsse.provider;

import java.util.List;

import javax.net.ssl.SNIServerName;

import org.bouncycastle.jsse.BCExtendedSSLSession;

class ExportSSLSession_8
    extends ExportSSLSession_7
{
    ExportSSLSession_8(BCExtendedSSLSession sslSession)
    {
        super(sslSession);
    }

    public List<SNIServerName> getRequestedServerNames()
    {
        return JsseUtils_8.exportSNIServerNames(sslSession.getRequestedServerNames());
    }
}
