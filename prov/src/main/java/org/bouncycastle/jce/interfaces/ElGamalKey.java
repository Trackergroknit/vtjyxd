// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.jce.interfaces;

import javax.crypto.interfaces.DHKey;

import org.bouncycastle.jce.spec.ElGamalParameterSpec;

public interface ElGamalKey
    extends DHKey
{
    public ElGamalParameterSpec getParameters();
}
