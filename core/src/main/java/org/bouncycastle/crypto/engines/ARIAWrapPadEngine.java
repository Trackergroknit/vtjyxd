// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.crypto.engines;

public class ARIAWrapPadEngine
    extends RFC5649WrapEngine
{
    public ARIAWrapPadEngine()
    {
        super(new ARIAEngine());
    }
}
