// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.openpgp.operator;

import java.util.Date;

public abstract class PGPKeyPairGeneratorProvider
{
    public abstract PGPKeyPairGenerator get(int version, Date creationTime);
}
