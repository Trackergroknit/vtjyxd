// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.crypto;

import java.io.IOException;
import java.io.InputStream;

import org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public interface KeyParser
{
    AsymmetricKeyParameter readKey(InputStream stream)
        throws IOException;
}
