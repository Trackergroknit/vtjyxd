// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.math.ec;

public interface PreCompCallback
{
    PreCompInfo precompute(PreCompInfo existing);
}
