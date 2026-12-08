// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.util.test;

public class TestFailedException 
    extends RuntimeException
{
    private TestResult _result;
    
    public TestFailedException(
        TestResult result)
    {
        _result = result;
    }
    
    public TestResult getResult()
    {
        return _result;
    }
}
