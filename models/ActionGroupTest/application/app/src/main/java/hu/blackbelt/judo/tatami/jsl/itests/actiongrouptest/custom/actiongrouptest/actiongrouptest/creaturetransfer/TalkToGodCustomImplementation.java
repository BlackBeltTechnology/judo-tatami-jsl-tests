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

package hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.custom.actiongrouptest.actiongrouptest.creaturetransfer;

import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.creaturetransfer.CreatureTransferDao;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.planettransfer.PlanetTransfer;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.signtransfer.SignTransfer;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.signtransfer.SignTransferDao;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.signtransfer.SignTransferForCreate;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.custom.actiongrouptest.actiongrouptest.planettransfer.SendASignCustomImplementation;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.operation.actiongrouptest.actiongrouptest.planettransfer.SendASign;
import lombok.Getter;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import java.util.Optional;

/**
 * 
 * 
 * // (jsl/ActionGroupTest/ActionGroupTest/CreatureTransfer/talkToGod)/CreateEmptyOperationBody
 * 
 * Usage:
 *  1. Rename this file from TalkToGodCustomImplementation.java.default to TalkToGodCustomImplementation.java
 *  2. Implement method
 *  3. To ignore the generation of TalkToGodCustomImplementation.java.default file, put it to .generator-ignore file
 *  4. To inject dao, import @org.osgi.service.component.annotations.* package and use @Reference annotation
 */
@org.osgi.service.component.annotations.Component(immediate = true, service = hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.operation.actiongrouptest.actiongrouptest.creaturetransfer.TalkToGod.class)
public class TalkToGodCustomImplementation implements hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.operation.actiongrouptest.actiongrouptest.creaturetransfer.TalkToGod {

    @Reference
    SignTransferDao signTransferDao;

    @Reference
    CreatureTransferDao creatureTransferDao;

    @Reference
    SendASign sendASign;

    @Override
    public void accept(hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.creaturetransfer.CreatureTransfer _this, hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.messagetransfer.MessageTransfer message)  {
        SignTransfer signTransfer = signTransferDao.create(SignTransferForCreate.builder().withSign("lights").withSupernatural(true).build());

        Optional<PlanetTransfer> planetTransfer = creatureTransferDao.queryPlanet(_this);
        if (planetTransfer.isPresent()) {
            sendASign.accept(planetTransfer.get(), signTransfer);
        } else {
            signTransferDao.addCreatures(signTransfer, _this);
        }
    }

}
