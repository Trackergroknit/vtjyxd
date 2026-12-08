// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.est.jcajce;

import javax.net.ssl.SSLSocketFactory;

/**
 * Implementations provide SSL socket factories.
 */
public interface SSLSocketFactoryCreator
{
    SSLSocketFactory createFactory()
        throws Exception;

    boolean isTrusted();
}
