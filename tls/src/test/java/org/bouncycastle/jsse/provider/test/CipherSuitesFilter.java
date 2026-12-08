// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.jsse.provider.test;

interface CipherSuitesFilter
{
    boolean isIgnored(String cipherSuite);

    boolean isPermitted(String cipherSuite);
}
