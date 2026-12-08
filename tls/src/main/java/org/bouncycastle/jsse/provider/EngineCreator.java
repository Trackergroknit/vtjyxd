// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.jsse.provider;

import java.security.GeneralSecurityException;

interface EngineCreator
{
    Object createInstance(Object constructorParameter)
        throws GeneralSecurityException;
}
