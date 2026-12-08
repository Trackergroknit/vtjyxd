// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.pqc.legacy.sphincsplus;

interface SPHINCSPlusEngineProvider
{
    int getN();

    SPHINCSPlusEngine get();
}
