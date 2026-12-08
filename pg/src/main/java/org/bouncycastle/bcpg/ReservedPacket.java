// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.bcpg;

public class ReservedPacket
    extends InputStreamPacket
{
    public ReservedPacket(BCPGInputStream in)
    {
        this(in, false);
    }

    public ReservedPacket(BCPGInputStream in, boolean newPacketFormat)
    {
        super(in, RESERVED, newPacketFormat);
    }
}
