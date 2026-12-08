// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.tls;

public abstract class ServerOnlyTlsAuthentication
    implements TlsAuthentication
{
    public final TlsCredentials getClientCredentials(CertificateRequest certificateRequest)
    {
        return null;
    }
}
