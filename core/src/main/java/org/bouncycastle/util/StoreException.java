// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.util;

/**
 * Exception thrown if there's an issue doing a match in store.
 */
public class StoreException
    extends RuntimeException
{
    private Throwable _e;

    /**
     * Basic Constructor.
     *
     * @param msg message to be associated with this exception.
     * @param cause the throwable that caused this exception to be raised.
     */
    public StoreException(String msg, Throwable cause)
    {
        super(msg);
        _e = cause;
    }

    public Throwable getCause()
    {
        return _e;
    }
}
