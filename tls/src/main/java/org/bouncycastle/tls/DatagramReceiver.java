// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.tls;

import java.io.IOException;

public interface DatagramReceiver
{
    int getReceiveLimit() throws IOException;

    /**
     * A waitMillis of zero is interpreted as an infinite timeout.
     */
    int receive(byte[] buf, int off, int len, int waitMillis) throws IOException;
}
