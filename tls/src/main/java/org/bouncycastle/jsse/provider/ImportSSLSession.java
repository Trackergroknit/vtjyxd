// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.jsse.provider;

import javax.net.ssl.SSLSession;

interface ImportSSLSession
{
    SSLSession unwrap();
}
