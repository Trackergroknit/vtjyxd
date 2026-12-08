// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.jsse.provider;

import java.security.KeyStore;

class KeyStoreConfig
{
    final KeyStore keyStore;
    final char[] password;

    KeyStoreConfig(KeyStore keyStore, char[] password)
    {
        this.keyStore = keyStore;
        this.password = password;
    }
}
