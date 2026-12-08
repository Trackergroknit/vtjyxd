// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.math.field;

import java.math.BigInteger;

public interface FiniteField
{
    BigInteger getCharacteristic();

    int getDimension();
}
