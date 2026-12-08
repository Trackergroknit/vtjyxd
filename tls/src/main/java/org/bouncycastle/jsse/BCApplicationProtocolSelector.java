// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.jsse;

import java.util.List;

public interface BCApplicationProtocolSelector<T>
{
    String select(T transport, List<String> protocols);
}
