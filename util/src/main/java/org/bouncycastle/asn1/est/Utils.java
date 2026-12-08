// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.asn1.est;

class Utils
{
    static AttrOrOID[] clone(AttrOrOID[] ids)
    {
        AttrOrOID[] tmp = new AttrOrOID[ids.length];

        System.arraycopy(ids, 0, tmp, 0, ids.length);

        return tmp;
    }
}
