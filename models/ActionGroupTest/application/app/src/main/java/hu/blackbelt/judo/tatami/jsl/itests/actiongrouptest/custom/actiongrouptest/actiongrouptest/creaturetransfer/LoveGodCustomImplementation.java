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

package hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.custom.actiongrouptest.actiongrouptest.creaturetransfer;

import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.creaturetransfer.CreatureTransfer;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.messagetransfer.MessageTransfer;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.messagetransfer.MessageTransferDao;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.messagetransfer.MessageTransferForCreate;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.operation.actiongrouptest.actiongrouptest.creaturetransfer.LoveGod;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 *
 *
 * // (jsl/ActionGroupTest/ActionGroupTest/CreatureTransfer/loveGod)/CreateEmptyOperationBody
 *
 * Usage:
 *  1. Rename this file from LoveGodCustomImplementation.java.default to LoveGodCustomImplementation.java
 *  2. Implement method
 *  3. To ignore the generation of LoveGodCustomImplementation.java.default file, put it to .generator-ignore file
 *  4. To inject dao, import @org.osgi.service.component.annotations.* package and use @Reference annotation
 */
@Component(immediate = true, service = LoveGod.class)
public class LoveGodCustomImplementation implements LoveGod {

    @Reference
    MessageTransferDao messageTransferDao;

    @Override
    public MessageTransfer apply(CreatureTransfer _this) {
        return messageTransferDao.create(MessageTransferForCreate.builder().withMessage("I love you, God!").build());
    }

}
