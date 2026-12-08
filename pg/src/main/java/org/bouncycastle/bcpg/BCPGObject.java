// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.bcpg;

import java.io.IOException;

import org.bouncycastle.util.Encodable;

/**
 * Base class for a PGP object.
 */
public abstract class BCPGObject
    implements Encodable
{
    public byte[] getEncoded()
        throws IOException
    {
        return BCPGOutputStream.getEncoded(this);
    }

    public abstract void encode(BCPGOutputStream out)
        throws IOException;
}
