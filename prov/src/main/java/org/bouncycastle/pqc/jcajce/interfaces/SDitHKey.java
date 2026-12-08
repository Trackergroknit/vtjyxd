// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.pqc.jcajce.interfaces;

import java.security.Key;

import org.bouncycastle.pqc.jcajce.spec.SDitHParameterSpec;

public interface SDitHKey
    extends Key
{
    /**
     * Return the parameter spec associated with this SDitH key.
     */
    SDitHParameterSpec getParameterSpec();
}
