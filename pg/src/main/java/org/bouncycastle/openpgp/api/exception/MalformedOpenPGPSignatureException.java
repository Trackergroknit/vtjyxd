// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.openpgp.api.exception;

import org.bouncycastle.openpgp.api.OpenPGPSignature;

/**
 * An OpenPGP Signature is malformed (missing required subpackets, etc.).
 */
public class MalformedOpenPGPSignatureException
        extends OpenPGPSignatureException
{

    public MalformedOpenPGPSignatureException(OpenPGPSignature signature, String message)
    {
        super(signature, message);
    }
}
