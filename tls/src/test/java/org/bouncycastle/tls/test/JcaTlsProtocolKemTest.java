// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.tls.test;

import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.bouncycastle.tls.crypto.impl.jcajce.JcaTlsCryptoProvider;

import java.security.SecureRandom;

public class JcaTlsProtocolKemTest
    extends TlsProtocolKemTest
{
    public JcaTlsProtocolKemTest()
    {
        super(new JcaTlsCryptoProvider().setProvider(new BouncyCastleProvider()).create(new SecureRandom()));
    }
}
