// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.pqc.crypto.sqisign;

/**
 * {@code ec_bary_coordinates_t}: (u, v, w) with P + Q = (u - v : w) and P - Q = (u + v : w) for two points P and Q,
 * see {@link EcArith#pointsToBaryCoordinates}.
 */
final class EcBaryCoordinates
{
    final Fp2 u = new Fp2();
    final Fp2 v = new Fp2();
    final Fp2 w = new Fp2();
}
