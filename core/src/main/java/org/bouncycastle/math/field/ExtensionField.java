// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.math.field;

public interface ExtensionField extends FiniteField
{
    FiniteField getSubfield();

    int getDegree();
}
