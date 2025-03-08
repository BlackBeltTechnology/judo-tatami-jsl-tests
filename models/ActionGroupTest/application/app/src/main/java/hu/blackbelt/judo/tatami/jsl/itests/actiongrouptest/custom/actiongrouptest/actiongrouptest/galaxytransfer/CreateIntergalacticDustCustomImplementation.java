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

import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.galaxytransfer.GalaxyTransfer;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.galaxytransfer.GalaxyTransferDao;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.mattercreator.MatterCreator;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.mattertransfer.MatterTransferForCreate;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.mattertype.MatterType;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.operation.actiongrouptest.actiongrouptest.galaxytransfer.CreateIntergalacticDust;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * 
 * 
 * // (jsl/ActionGroupTest/ActionGroupTest/GalaxyTransfer/createIntergalacticDust)/CreateEmptyOperationBody
 * 
 * Usage:
 *  1. Rename this file from CreateIntergalacticDustCustomImplementation.java.default to CreateIntergalacticDustCustomImplementation.java
 *  2. Implement method
 *  3. To ignore the generation of CreateIntergalacticDustCustomImplementation.java.default file, put it to .generator-ignore file
 *  4. To inject dao, import @org.osgi.service.component.annotations.* package and use @Reference annotation
 */
@Component(immediate = true, service = CreateIntergalacticDust.class)
public class CreateIntergalacticDustCustomImplementation implements CreateIntergalacticDust {

    @Reference
    GalaxyTransferDao galaxyTransferDao;

    @Override
    public void accept(GalaxyTransfer _this, MatterCreator matterCreator)  {
        Double matter = matterCreator.getMass() != null ? matterCreator.getMass().get() : null;
        String shortNote = matterCreator.getShortNote() != null ? matterCreator.getShortNote().get() : null;

        if (matter != null) {
            galaxyTransferDao.createMatter(_this, MatterTransferForCreate.builder()
                    .withType(MatterType.intergalacticDust)
                    .withMass(matter)
                    .withShortName(shortNote)
                    .build()
            );
        }
    }

}
