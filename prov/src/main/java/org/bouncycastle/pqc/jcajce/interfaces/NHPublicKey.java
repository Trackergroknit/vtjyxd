// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.pqc.jcajce.interfaces;

import java.security.PublicKey;

public interface NHPublicKey
    extends NHKey, PublicKey
{
    byte[] getPublicData();
}
