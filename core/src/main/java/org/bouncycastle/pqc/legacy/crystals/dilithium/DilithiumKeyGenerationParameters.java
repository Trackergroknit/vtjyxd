// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.pqc.legacy.crystals.dilithium;

import java.security.SecureRandom;

import org.bouncycastle.crypto.KeyGenerationParameters;

public class DilithiumKeyGenerationParameters
    extends KeyGenerationParameters
{
    private final DilithiumParameters params;

    public DilithiumKeyGenerationParameters(
        SecureRandom random,
        DilithiumParameters dilithiumParameters)
    {
        super(random, 256);
        this.params = dilithiumParameters;
    }

    public DilithiumParameters getParameters()
    {
        return params;
    }
}
