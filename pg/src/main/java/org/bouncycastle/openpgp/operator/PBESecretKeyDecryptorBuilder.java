// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.openpgp.operator;

import org.bouncycastle.openpgp.PGPException;

public interface PBESecretKeyDecryptorBuilder
{
    PBESecretKeyDecryptor build(char[] passphrase)
            throws PGPException;
}
