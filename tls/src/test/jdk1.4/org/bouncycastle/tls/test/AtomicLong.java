// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.tls.test;

/**
 * For jdk1.4
 */
public class AtomicLong
{
    long counter = 0;

    public AtomicLong(long start)
    {
        this.counter = start;
    }

    public long getAndIncrement()
    {
        synchronized (this)
        {
            return counter++;
        }
    }
}
