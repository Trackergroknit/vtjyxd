// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.bcpg;

import java.io.IOException;

/**
 * Key class for unknown/unsupported OpenPGP key types.
 */
public class UnknownBCPGKey
    extends OctetArrayBCPGKey
{
    public UnknownBCPGKey(int length, BCPGInputStream in)
        throws IOException
    {
        super(length, in);
    }

    public UnknownBCPGKey(int length, byte[] key)
    {
        super(length, key);
    }
}
