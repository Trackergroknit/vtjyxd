// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.tls;

import org.bouncycastle.tls.crypto.TlsSecret;

public interface TlsPSK
{
    byte[] getIdentity();

    TlsSecret getKey();

    int getPRFAlgorithm();
}
