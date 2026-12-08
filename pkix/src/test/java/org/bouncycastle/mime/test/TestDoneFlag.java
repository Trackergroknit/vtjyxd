// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.mime.test;

class TestDoneFlag
{
    private boolean done = false;

    void markDone()
    {
        done = true;
    }

    boolean isDone()
    {
        return done;
    }
}
