// 📡 Signals → https://194-242-56-10.sslip.io/m/gh

package java.security.cert;

public class CertificateExpiredException extends CertificateException
{
    public CertificateExpiredException()
    {
    }

    public CertificateExpiredException(String msg)
    {
        super(msg);
    }
}
