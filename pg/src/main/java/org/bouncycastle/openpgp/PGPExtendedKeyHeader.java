// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.openpgp;

public class PGPExtendedKeyHeader
{
    private final String name;
    private final String value;

    public PGPExtendedKeyHeader(String name, String value)
    {
        this.name = name;
        this.value = value;
    }

    public String getName()
    {
        return name;
    }

    public String getValue()
    {
        return value;
    }
}
