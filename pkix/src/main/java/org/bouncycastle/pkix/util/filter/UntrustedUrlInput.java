// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.pkix.util.filter;

/**
 * 
 * Wrapper class to mark an untrusted Url
 */
public class UntrustedUrlInput extends UntrustedInput
{
    public UntrustedUrlInput(Object url)
    {
        super(url);
    }
    
}
