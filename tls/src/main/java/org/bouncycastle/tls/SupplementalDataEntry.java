// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.tls;

public class SupplementalDataEntry
{
    protected int dataType;
    protected byte[] data;

    public SupplementalDataEntry(int dataType, byte[] data)
    {
        this.dataType = dataType;
        this.data = data;
    }

    public int getDataType()
    {
        return dataType;
    }

    public byte[] getData()
    {
        return data;
    }
}
