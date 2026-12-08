// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.bcpg;

import java.io.IOException;

public class ArmoredInputException
    extends IOException
{
    public ArmoredInputException(String msg)
    {
        super(msg);
    }
}
