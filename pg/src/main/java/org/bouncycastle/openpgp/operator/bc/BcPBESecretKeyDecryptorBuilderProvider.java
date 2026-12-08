// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.openpgp.operator.bc;

import org.bouncycastle.openpgp.operator.PBESecretKeyDecryptorBuilder;
import org.bouncycastle.openpgp.operator.PBESecretKeyDecryptorBuilderProvider;

public class BcPBESecretKeyDecryptorBuilderProvider
    implements PBESecretKeyDecryptorBuilderProvider
{
    @Override
    public PBESecretKeyDecryptorBuilder provide()
    {
        return new BcPBESecretKeyDecryptorBuilder(new BcPGPDigestCalculatorProvider());
    }
}
