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
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.creaturetransfer.CreatureTransferDao;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.planettransfer.PlanetTransfer;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.operation.actiongrouptest.actiongrouptest.planettransfer.RewardCreature;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * // (jsl/ActionGroupTest/ActionGroupTest/PlanetTransfer/rewardCreature)/CreateEmptyOperationBody
 * <p>
 * Usage:
 * 1. Rename this file from RewardCreatureCustomImplementation.java.default to RewardCreatureCustomImplementation.java
 * 2. Implement method
 * 3. To ignore the generation of RewardCreatureCustomImplementation.java.default file, put it to .generator-ignore file
 * 4. To inject dao, import @org.osgi.service.component.annotations.* package and use @Reference annotation
 */
@Component(immediate = true, service = RewardCreature.class)
public class RewardCreatureCustomImplementation implements RewardCreature {

    @Reference
    CreatureTransferDao creatureTransferDao;

    @Override
    public void accept(PlanetTransfer _this, CreatureTransfer creature) {
        CreatureTransfer creatureTransfer = creatureTransferDao.getById(creature.identifier().getIdentifier()).orElseThrow();
        creatureTransfer.setRewarded(creatureTransfer.getRewarded().orElseThrow() + 1);
        creatureTransferDao.update(creatureTransfer);
    }

}
