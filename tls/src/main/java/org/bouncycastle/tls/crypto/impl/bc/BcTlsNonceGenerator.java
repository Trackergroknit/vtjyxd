// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.tls.crypto.impl.bc;

import org.bouncycastle.crypto.prng.RandomGenerator;
import org.bouncycastle.tls.crypto.TlsNonceGenerator;

final class BcTlsNonceGenerator
    implements TlsNonceGenerator
{
    private final RandomGenerator randomGenerator;

    BcTlsNonceGenerator(RandomGenerator randomGenerator)
    {
        this.randomGenerator = randomGenerator;
    }

    public byte[] generateNonce(int size)
    {
        byte[] nonce = new byte[size];
        randomGenerator.nextBytes(nonce);
        return nonce;
    }
}
