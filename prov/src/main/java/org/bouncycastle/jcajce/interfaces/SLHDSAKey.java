// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.jcajce.interfaces;

import java.security.Key;

import org.bouncycastle.jcajce.spec.SLHDSAParameterSpec;

public interface SLHDSAKey
    extends Key
{
    /**
     * Return the parameters for this key.
     *
     * @return a SLHDSAParameterSpec
     */
    SLHDSAParameterSpec getParameterSpec();
}
