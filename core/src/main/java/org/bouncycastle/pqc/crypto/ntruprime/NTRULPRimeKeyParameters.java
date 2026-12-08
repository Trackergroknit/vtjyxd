// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.pqc.crypto.ntruprime;

import org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public class NTRULPRimeKeyParameters
    extends AsymmetricKeyParameter
{
    private final NTRULPRimeParameters params;

    public NTRULPRimeKeyParameters(boolean privateKey, NTRULPRimeParameters params)
    {
        super(privateKey);
        this.params = params;
    }

    public NTRULPRimeParameters getParameters()
    {
        return params;
    }
}
