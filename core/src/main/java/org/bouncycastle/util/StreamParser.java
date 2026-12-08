// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.util;

import java.util.Collection;

public interface StreamParser
{
    Object read() throws StreamParsingException;

    Collection readAll() throws StreamParsingException;
}
