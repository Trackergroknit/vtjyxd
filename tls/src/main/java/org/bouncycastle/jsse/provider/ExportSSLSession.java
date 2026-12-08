// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.jsse.provider;

import org.bouncycastle.jsse.BCExtendedSSLSession;

interface ExportSSLSession
{
    BCExtendedSSLSession unwrap();
}
