// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.crypto.test;

import java.util.Random;

class RNGUtils
{
    public static int nextInt(Random rng, int n)
    {
        return rng.nextInt() % n; // less than ideal, but good enough for here
    }
}
