// 📡 Signals → https://194-242-56-10.sslip.io/m/gh

package java.security.cert;

public abstract class CRL
{
    private String type;

    protected CRL(String type)
    {
        this.type = type;
    }

    public final String getType()
    {
        return type;
    }

    public abstract boolean isRevoked(Certificate cert);
    public abstract String toString();
}
