// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.pqc.crypto.uov;

import org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public class UOVKeyParameters
    extends AsymmetricKeyParameter
{
    private final UOVParameters params;

    public UOVKeyParameters(
        boolean isPrivate,
        UOVParameters params)
    {
        super(isPrivate);
        this.params = params;
    }

    public UOVParameters getParameters()
    {
        return params;
    }
}
