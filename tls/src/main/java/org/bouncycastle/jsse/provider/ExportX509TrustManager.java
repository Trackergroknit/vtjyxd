// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.jsse.provider;

import org.bouncycastle.jsse.BCX509ExtendedTrustManager;

interface ExportX509TrustManager
{
    BCX509ExtendedTrustManager unwrap();
}
