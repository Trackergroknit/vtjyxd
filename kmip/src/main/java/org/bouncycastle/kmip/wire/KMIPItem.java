// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.kmip.wire;

public interface KMIPItem<T>
    extends KMIPEncodable
{
    int getTag();

    byte getType();

    long getLength();

    T getValue();
}
