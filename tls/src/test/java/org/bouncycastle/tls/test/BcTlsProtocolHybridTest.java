// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.tls.test;

import org.bouncycastle.tls.crypto.impl.bc.BcTlsCrypto;

public class BcTlsProtocolHybridTest
    extends TlsProtocolHybridTest
{
    public BcTlsProtocolHybridTest()
    {
        super(new BcTlsCrypto());
    }
}
