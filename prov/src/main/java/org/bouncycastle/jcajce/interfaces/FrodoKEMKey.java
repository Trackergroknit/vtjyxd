// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.jcajce.interfaces;

import java.security.Key;

import org.bouncycastle.jcajce.spec.FrodoKEMParameterSpec;

public interface FrodoKEMKey
    extends Key
{
    /**
     * Return the parameters for this key.
     *
     * @return a FrodoKEMParameterSpec
     */
    FrodoKEMParameterSpec getParameterSpec();
}
