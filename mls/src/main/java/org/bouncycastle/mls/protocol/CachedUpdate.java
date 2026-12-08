// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.mls.protocol;

import org.bouncycastle.mls.codec.Proposal;
import org.bouncycastle.util.Arrays;

public class CachedUpdate
{
    byte[] updateSk;
    Proposal.Update update;

    public CachedUpdate(byte[] updateSk, Proposal.Update update)
    {
        this.updateSk = updateSk;
        this.update = update;
    }

    public void reset()
    {
        this.update = null;
        Arrays.clear(this.updateSk);
    }
}
