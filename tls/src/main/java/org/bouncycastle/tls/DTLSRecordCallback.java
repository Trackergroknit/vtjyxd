// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.tls;

public interface DTLSRecordCallback
{
    /**
     * Called when a record is accepted by the record layer.
     * @param flags see {@link DTLSRecordFlags} for constants.
     */
    void recordAccepted(int flags);
}
