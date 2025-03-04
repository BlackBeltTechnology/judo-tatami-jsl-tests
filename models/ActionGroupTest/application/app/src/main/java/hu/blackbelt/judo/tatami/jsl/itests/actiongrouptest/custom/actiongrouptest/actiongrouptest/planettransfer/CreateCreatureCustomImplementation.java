//////////////////////////////////////////////////////////////////////////////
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
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.creaturetransfer.CreatureTransferDao;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.creaturetransfer.CreatureTransferForCreate;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.planettransfer.PlanetTransfer;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.planettransfer.PlanetTransferDao;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.signtransfer.SignTransfer;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.signtransfer.SignTransferDao;
import org.osgi.service.component.annotations.Reference;

import java.util.Optional;

/**
 * 
 * 
 * // (jsl/ActionGroupTest/ActionGroupTest/PlanetTransfer/createCreature)/CreateEmptyOperationBody
 * 
 * Usage:
 *  1. Rename this file from CreateCreatureCustomImplementation.java.default to CreateCreatureCustomImplementation.java
 *  2. Implement method
 *  3. To ignore the generation of CreateCreatureCustomImplementation.java.default file, put it to .generator-ignore file
 *  4. To inject dao, import @org.osgi.service.component.annotations.* package and use @Reference annotation
 */
@org.osgi.service.component.annotations.Component(immediate = true, service = hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.operation.actiongrouptest.actiongrouptest.planettransfer.CreateCreature.class)
public class CreateCreatureCustomImplementation implements hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.operation.actiongrouptest.actiongrouptest.planettransfer.CreateCreature {

    @Reference
    CreatureTransferDao creatureTransferDao;

    @Reference
    PlanetTransferDao planetTransferDao;

    @Reference
    SignTransferDao signTransferDao;

    @Override
    public void accept(hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.planettransfer.PlanetTransfer _this, hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.creaturetemplate.CreatureTemplate template)  {
        String name = returnValueOfOptional(template.getName());
        CreatureTransfer creatureTransfer = planetTransferDao.createCreatures(_this, CreatureTransferForCreate.builder()
                .withName(name)
                .withId(template.getId())
                .build()
        );

        if(template.getSigns() == null) {
            return;
        }
        for (SignTransfer sign : template.getSigns()) {
            signTransferDao.addCreatures(sign, creatureTransfer);
        }
    }

    private <T> T returnValueOfOptional(Optional<T> optional) {
        if (optional == null) {
            return null;
        }
        return optional.orElse(null);
    }



}
