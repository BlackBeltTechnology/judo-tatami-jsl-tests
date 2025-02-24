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

package hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.custom.actiongrouptest.actiongrouptest.galaxytransfer;

import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.galaxy.GalaxyDao;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.galaxytransfer.GalaxyTransfer;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.galaxytransfer.GalaxyTransferDao;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.matter.MatterDao;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.matter.MatterForCreate;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.mattertransfer.MatterTransferForCreate;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.mattertype.MatterType;
import org.osgi.service.component.annotations.Reference;

/**
 * 
 * 
 * // (jsl/ActionGroupTest/ActionGroupTest/GalaxyTransfer/createInterstellarMedium)/CreateEmptyOperationBody
 * 
 * Usage:
 *  1. Rename this file from CreateInterstellarMediumCustomImplementation.java.default to CreateInterstellarMediumCustomImplementation.java
 *  2. Implement method
 *  3. To ignore the generation of CreateInterstellarMediumCustomImplementation.java.default file, put it to .generator-ignore file
 *  4. To inject dao, import @org.osgi.service.component.annotations.* package and use @Reference annotation
 */
@org.osgi.service.component.annotations.Component(immediate = true, service = hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.operation.actiongrouptest.actiongrouptest.galaxytransfer.CreateInterstellarMedium.class)
public class CreateInterstellarMediumCustomImplementation implements hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.operation.actiongrouptest.actiongrouptest.galaxytransfer.CreateInterstellarMedium {

    @Reference
    GalaxyTransferDao galaxyTransferDao;

    @Override
    public void accept(hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.galaxytransfer.GalaxyTransfer _this, hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.mattercreator.MatterCreator matterCreator) {
        Double matter = matterCreator.getMass() != null ? matterCreator.getMass().get() : null;
        String shortNote = matterCreator.getShortNote() != null ? matterCreator.getShortNote().get() : null;

        if (matter != null) {
            galaxyTransferDao.createMatter(_this, MatterTransferForCreate.builder()
                    .withType(MatterType.interstellarMedium)
                    .withMass(matter)
                    .withShortName(shortNote)
                    .build()
            );
        }
    }

}
