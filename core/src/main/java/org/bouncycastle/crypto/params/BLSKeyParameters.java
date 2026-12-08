// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.crypto.params;

public class BLSKeyParameters
    extends AsymmetricKeyParameter
{
    private final BLSParameters params;

    public BLSKeyParameters(
        boolean isPrivate,
        BLSParameters params)
    {
        super(isPrivate);
        this.params = params;
    }

    public BLSParameters getParameters()
    {
        return params;
    }
}
