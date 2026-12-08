// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.pqc.crypto.sqisign;

import java.security.SecureRandom;

import org.bouncycastle.crypto.KeyGenerationParameters;

public class SQIsignKeyGenerationParameters
    extends KeyGenerationParameters
{
    private final SQIsignParameters params;

    public SQIsignKeyGenerationParameters(SecureRandom random, SQIsignParameters params)
    {
        super(random, -1);
        this.params = params;
    }

    public SQIsignParameters getParameters()
    {
        return params;
    }
}
