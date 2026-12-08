// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.tls;

/**
 * Note that the values here are implementation-specific and arbitrary. It is recommended not to
 * depend on the particular values (e.g. serialization).
 */
public class NamedGroupRole
{
    public static final int dh = 1;
    public static final int ecdh = 2;
    public static final int ecdsa = 3;
    public static final int kem = 4;
}
