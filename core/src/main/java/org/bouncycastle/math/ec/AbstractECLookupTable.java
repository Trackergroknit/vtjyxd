// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.math.ec;

public abstract class AbstractECLookupTable
    implements ECLookupTable
{
    public ECPoint lookupVar(int index)
    {
        return lookup(index);
    }
}
