// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.tls.crypto;

import java.io.IOException;
import java.io.OutputStream;

public interface TlsStreamSigner
{
    OutputStream getOutputStream() throws IOException;

    byte[] getSignature() throws IOException;
}
