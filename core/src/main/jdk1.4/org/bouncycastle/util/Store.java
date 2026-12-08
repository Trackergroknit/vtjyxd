// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.util;

import java.util.Collection;

public interface Store
{
    Collection getMatches(Selector selector)
        throws StoreException;
}
