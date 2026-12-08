// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.tls;

/**
 * Processor interface for an SRP identity.
 */
public interface TlsSRPIdentity
{
    byte[] getSRPIdentity();

    byte[] getSRPPassword();
}
