// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.oer.its.ieee1609dot2.basetypes;

import org.bouncycastle.asn1.ASN1OctetString;

public class HashedId32
    extends HashedId
{

    public HashedId32(byte[] string)
    {
        super(string);
        if (string.length != 32)
        {
            throw new IllegalArgumentException("hash id not 32 bytes");
        }
    }

    public static HashedId32 getInstance(Object src)
    {
        if (src instanceof HashedId32)
        {
            return (HashedId32)src;
        }
        if (src != null)
        {
            byte[] octetString = ASN1OctetString.getInstance(src).getOctets();
            return new HashedId32(octetString);
        }
        return null;
    }
}
