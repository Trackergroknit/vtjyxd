// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.jce.interfaces;

import java.security.PublicKey;

import org.bouncycastle.math.ec.ECPoint;

/**
 * interface for elliptic curve public keys.
 */
public interface ECPublicKey
    extends ECKey, PublicKey
{
    /**
     * return the public point Q
     */
    public ECPoint getQ();
}
