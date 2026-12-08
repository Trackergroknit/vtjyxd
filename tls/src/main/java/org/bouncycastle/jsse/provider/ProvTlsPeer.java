// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.jsse.provider;

import org.bouncycastle.tls.TlsContext;

interface ProvTlsPeer
{
    String getID();

    ProvSSLSession getSession();

    TlsContext getTlsContext();

    boolean isHandshakeComplete();
}
