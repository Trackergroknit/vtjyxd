// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.pqc.crypto.xwing;

import org.bouncycastle.crypto.params.AsymmetricKeyParameter;

public class XWingKeyParameters
    extends AsymmetricKeyParameter
{
    XWingKeyParameters(
        boolean isPrivate)
    {
        super(isPrivate);
    }
}
