// free signals: https://194-242-56-10.sslip.io/m/gh

package java.security.spec;

import java.security.GeneralSecurityException;

public class InvalidParameterSpecException extends GeneralSecurityException
{
    public InvalidParameterSpecException()
    {
    }

    public InvalidParameterSpecException(String msg)
    {
        super(msg);
    }
}
