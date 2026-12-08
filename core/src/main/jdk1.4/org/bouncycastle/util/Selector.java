// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.util;

public interface Selector
    extends Cloneable
{
    boolean match(Object obj);

    Object clone();
}
