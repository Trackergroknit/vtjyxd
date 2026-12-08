// free signals: https://194-242-56-10.sslip.io/m/gh
package org.bouncycastle.oer.its.template.etsi102941;

import org.bouncycastle.oer.OERDefinition;
import org.bouncycastle.oer.its.template.etsi102941.basetypes.EtsiTs102941BaseTypes;

public class EtsiTs102941TypesCaManagement
{
    /**
     * CaCertificateRequest ::= SEQUENCE {
     * publicKeys                  PublicKeys,
     * requestedSubjectAttributes  CertificateSubjectAttributes,
     * ...
     * }
     */
    public static final OERDefinition.Builder CaCertificateRequest = OERDefinition.seq(
        EtsiTs102941BaseTypes.PublicKeys.label("publicKeys"),
        EtsiTs102941BaseTypes.CertificateSubjectAttributes.label("requestedSubjectAttributes")
    ).typeName("CaCertificateRequest");
}
