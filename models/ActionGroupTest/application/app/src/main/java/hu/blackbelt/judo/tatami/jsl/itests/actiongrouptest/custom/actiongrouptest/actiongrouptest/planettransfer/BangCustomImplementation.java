/// ///////////////////////////////////////////////////////////////////////////
// G E N E R A T E D    C L A S S
// ------------------------------
// Factory expression: #allCustomizableOperations(#model)
// Path expression: '/'+#emptyCustomOperationOsgiParentPath(#self)+'/'+#emptyCustomOperationOsgiName(#self)+'.java.default'
// Template name: empty-custom-operation-implementation-osgi.java
// Template file: osgi/empty-custom-operation-implementation-osgi.java.hbs
// Debug: false
// Payload validator: false
// Optional types: false

package hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.custom.actiongrouptest.actiongrouptest.planettransfer;

import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.divisionbyzerobythorhammer.DivisionByZeroByThorHammer;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.divisionbyzerobythorhammer.DivisionByZeroByThorHammerException;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.planettransfer.PlanetTransfer;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.operation.actiongrouptest.actiongrouptest.planettransfer.Bang;
import org.osgi.service.component.annotations.Component;

/**
 * // (jsl/ActionGroupTest/ActionGroupTest/PlanetTransfer/bang)/CreateEmptyOperationBody
 * <p>
 * Usage:
 * 1. Rename this file from BangCustomImplementation.java.default to BangCustomImplementation.java
 * 2. Implement method
 * 3. To ignore the generation of BangCustomImplementation.java.default file, put it to .generator-ignore file
 * 4. To inject dao, import @org.osgi.service.component.annotations.* package and use @Reference annotation
 */
@Component(immediate = true, service = Bang.class)
public class BangCustomImplementation implements Bang {

    @Override
    public void accept(PlanetTransfer _this) throws DivisionByZeroByThorHammerException {
        DivisionByZeroByThorHammer msg = DivisionByZeroByThorHammer.builder()
                .withKickBack("Hit it hard")
                .build();
        throw new DivisionByZeroByThorHammerException(msg);
    }

}
