// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.pqc.legacy.sphincsplus;

class NodeEntry
{
    final byte[] nodeValue;
    final int nodeHeight;

    NodeEntry(byte[] nodeValue, int nodeHeight)
    {
        this.nodeValue = nodeValue;
        this.nodeHeight = nodeHeight;
    }
}
