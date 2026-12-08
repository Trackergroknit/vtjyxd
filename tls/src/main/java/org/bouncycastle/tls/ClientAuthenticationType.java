// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.tls;

public class ClientAuthenticationType
{
    /*
     * RFC 5077 4
     */
    public static final short anonymous = 0;
    public static final short certificate_based = 1;
    public static final short psk = 2;
}
