// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.openssl;

import java.io.IOException;

interface PEMKeyPairParser
{
    PEMKeyPair parse(byte[] encoding)
        throws IOException;
}
