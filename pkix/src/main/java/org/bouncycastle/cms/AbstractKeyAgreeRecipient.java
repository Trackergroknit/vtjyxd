// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.cms;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public abstract class AbstractKeyAgreeRecipient
    extends AbstractRecipient
    implements KeyAgreeRecipient
{
    protected boolean isEC(ASN1ObjectIdentifier algorithmOID)
    {
        return CMSUtils.isEC(algorithmOID);
    }

    protected boolean isHKDF(ASN1ObjectIdentifier algorithmOID)
    {
        return CMSUtils.isHKDF(algorithmOID);
    }

    protected boolean isMQV(ASN1ObjectIdentifier algorithmOID)
    {
        return CMSUtils.isMQV(algorithmOID);
    }

    protected boolean isRFC2631(ASN1ObjectIdentifier algorithmOID)
    {
        return CMSUtils.isRFC2631(algorithmOID);
    }

    protected boolean isGOST(ASN1ObjectIdentifier algorithmOID)
    {
        return CMSUtils.isGOST(algorithmOID);
    }
}
