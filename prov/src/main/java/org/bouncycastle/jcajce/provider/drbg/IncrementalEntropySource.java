// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.jcajce.provider.drbg;

import org.bouncycastle.crypto.prng.EntropySource;

interface IncrementalEntropySource
    extends EntropySource
{
    /**
     * Pause allows for a gap between fetches. We only want this after we've initialised.
     *
     * @param pause time in milliseconds to pause in build up seed.
     * @return the resulting seed
     */
    byte[] getEntropy(long pause)
        throws InterruptedException;
}
