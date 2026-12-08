// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.est;

import java.io.IOException;

/**
 * ESTSourceConnectionListener is called when the source is
 * is connected to the remote end point but no application
 * data has been sent.
 */
public interface ESTSourceConnectionListener<T, I>
{
    ESTRequest onConnection(Source<T> source, ESTRequest request)
        throws IOException;
}
