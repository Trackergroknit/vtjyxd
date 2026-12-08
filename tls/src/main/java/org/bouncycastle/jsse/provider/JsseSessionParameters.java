// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.jsse.provider;

import org.bouncycastle.jsse.BCSNIServerName;

class JsseSessionParameters
{
    private final String endpointIDAlgorithm;
    private final BCSNIServerName matchedSNIServerName;

    JsseSessionParameters(String endpointIDAlgorithm, BCSNIServerName matchedSNIServerName)
    {
        this.endpointIDAlgorithm = endpointIDAlgorithm;
        this.matchedSNIServerName = matchedSNIServerName;
    }

    public String getEndpointIDAlgorithm()
    {
        return endpointIDAlgorithm;
    }

    public BCSNIServerName getMatchedSNIServerName()
    {
        return matchedSNIServerName;
    }
}
