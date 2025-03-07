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

import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.divisionbyzerobythorhammer.DivisionByZeroByThorHammer;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.divisionbyzerobythorhammer.DivisionByZeroByThorHammerException;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.entropy.Entropy;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.genesystype.GenesysType;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.stackoverflowinbigbang.StackOverflowInBigBang;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.stackoverflowinbigbang.StackOverflowInBigBangException;

import java.time.LocalDate;

/**
 * 
 * 
 * // (jsl/ActionGroupTest/ActionGroupTest/PlanetTransfer/createStaticChaos)/CreateEmptyOperationBody
 * 
 * Usage:
 *  1. Rename this file from CreateStaticChaosCustomImplementation.java.default to CreateStaticChaosCustomImplementation.java
 *  2. Implement method
 *  3. To ignore the generation of CreateStaticChaosCustomImplementation.java.default file, put it to .generator-ignore file
 *  4. To inject dao, import @org.osgi.service.component.annotations.* package and use @Reference annotation
 */
@org.osgi.service.component.annotations.Component(immediate = true, service = hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.operation.actiongrouptest.actiongrouptest.planettransfer.CreateStaticChaos.class)
public class CreateStaticChaosCustomImplementation implements hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.operation.actiongrouptest.actiongrouptest.planettransfer.CreateStaticChaos {

    @Override
    public hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.entropy.Entropy apply(hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.magicwand.MagicWand magic) throws hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.divisionbyzerobythorhammer.DivisionByZeroByThorHammerException, hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.stackoverflowinbigbang.StackOverflowInBigBangException {

            if (magic.getPerform() == null) {
                return Entropy.builder()
                        .withOhh("Test")
                        .build();
            } else if (magic.getPerform().get()== GenesysType.StackOverflowInBingBang) {
                StackOverflowInBigBang msg = StackOverflowInBigBang.builder()
                        .withGameOfLifeMessage("Test")
                        .withGodExists(false)
                        .withTheDateOfGenesis(LocalDate.now())
                        .build();

                throw new StackOverflowInBigBangException(msg);
            } else if (magic.getPerform().get() == GenesysType.DivisionByZeroByThorHammer) {
                DivisionByZeroByThorHammer msg = DivisionByZeroByThorHammer.builder()
                        .withKickBack("Test")
                        .build();

                throw new DivisionByZeroByThorHammerException(msg);
            }
            return null;    }

}
