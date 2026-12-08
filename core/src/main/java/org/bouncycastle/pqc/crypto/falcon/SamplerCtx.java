// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.pqc.crypto.falcon;

class SamplerCtx
{

    double sigma_min;
    FalconRNG p;

    SamplerCtx()
    {
        this.sigma_min = 0.0;
        this.p = new FalconRNG();
    }
}
