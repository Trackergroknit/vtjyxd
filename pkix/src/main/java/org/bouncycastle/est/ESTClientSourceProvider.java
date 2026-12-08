// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.est;

import java.io.IOException;

/**
 * ESTClientSourceProvider, implementations of this are expected to return a source.
 */
public interface ESTClientSourceProvider
{
    Source makeSource(String host, int port)
        throws IOException;
}
