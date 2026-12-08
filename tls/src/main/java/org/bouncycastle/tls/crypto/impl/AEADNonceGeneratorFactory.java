// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.tls.crypto.impl;

public interface AEADNonceGeneratorFactory
{
    AEADNonceGenerator create(byte[] baseNonce, int counterSizeInBits);
}
