// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.pqc.legacy.sphincsplus;

class IndexedDigest
{
    final long idx_tree;
    final int idx_leaf;
    final byte[] digest;

    IndexedDigest(long idx_tree, int idx_leaf, byte[] digest)
    {
        this.idx_tree = idx_tree;
        this.idx_leaf = idx_leaf;
        this.digest = digest;
    }
}
