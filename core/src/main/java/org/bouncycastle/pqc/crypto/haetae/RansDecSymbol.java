// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.pqc.crypto.haetae;

class RansDecSymbol
{
    public final int start; // Start of range
    public final int freq;  // Symbol frequency

    public RansDecSymbol(int start, int freq)
    {
        this.start = start;
        this.freq = freq;
    }
}