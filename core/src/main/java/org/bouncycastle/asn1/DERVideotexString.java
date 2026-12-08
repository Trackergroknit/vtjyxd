// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.asn1;

public class DERVideotexString
    extends ASN1VideotexString
{
    public DERVideotexString(byte[] octets)
    {
        this(octets, true);
    }

    DERVideotexString(byte[] contents, boolean clone)
    {
        super(contents, clone);
    }
}
