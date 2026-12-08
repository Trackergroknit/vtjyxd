// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.cert.dane;

import java.util.List;

public interface DANEEntryFetcher
{
    List getEntries() throws DANEException;
}
