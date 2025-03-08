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

import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.creaturetransfer.CreatureTransfer;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.planettransfer.PlanetTransfer;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.planettransfer.PlanetTransferDao;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.operation.actiongrouptest.actiongrouptest.planettransfer.ChooseTheMessiah;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import java.util.Optional;

/**
 * // (jsl/ActionGroupTest/ActionGroupTest/PlanetTransfer/chooseTheMessiah)/CreateEmptyOperationBody
 * <p>
 * Usage:
 * 1. Rename this file from ChooseTheMessiahCustomImplementation.java.default to ChooseTheMessiahCustomImplementation.java
 * 2. Implement method
 * 3. To ignore the generation of ChooseTheMessiahCustomImplementation.java.default file, put it to .generator-ignore file
 * 4. To inject dao, import @org.osgi.service.component.annotations.* package and use @Reference annotation
 */
@Component(immediate = true, service = ChooseTheMessiah.class)
public class ChooseTheMessiahCustomImplementation implements ChooseTheMessiah {

    @Reference
    PlanetTransferDao planetTransferDao;

    @Override
    public CreatureTransfer apply(PlanetTransfer _this) {
        PlanetTransfer planet = planetTransferDao.getById(_this.identifier().getIdentifier()).orElseThrow();
        Optional<CreatureTransfer> messiah = planetTransferDao.queryCreatures(planet).selectList().stream().findAny();
        return messiah.orElse(null);
    }


}
