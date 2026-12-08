// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.pqc.jcajce.interfaces;

import java.security.Key;

import org.bouncycastle.pqc.jcajce.spec.SmaugTParameterSpec;

public interface SmaugTKey
    extends Key
{
    /**
     * Return the parameters for this key.
     *
     * @return a SmaugTParameterSpec
     */
    SmaugTParameterSpec getParameterSpec();
}
