// free signals: https://194-242-56-10.sslip.io/m/gh

package java.security.cert;

import java.security.GeneralSecurityException;

public class CertificateException extends GeneralSecurityException
{
    public CertificateException()
    {
    }

    public CertificateException(String msg)
    {
        super(msg);
    }
}
