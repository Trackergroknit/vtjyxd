// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.jce.interfaces;

import java.math.BigInteger;

import javax.crypto.interfaces.DHPublicKey;

/**
 * @deprecated just use DHPublicKey.
 */
public interface ElGamalPublicKey
    extends ElGamalKey, DHPublicKey
{
    public BigInteger getY();
}
