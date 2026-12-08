// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.util;

public final class Times
{
    private static long NANOS_PER_MILLI = 1000000L;

    public static long nanoTime()
    {
        return NANOS_PER_MILLI * System.currentTimeMillis();
    }
}
