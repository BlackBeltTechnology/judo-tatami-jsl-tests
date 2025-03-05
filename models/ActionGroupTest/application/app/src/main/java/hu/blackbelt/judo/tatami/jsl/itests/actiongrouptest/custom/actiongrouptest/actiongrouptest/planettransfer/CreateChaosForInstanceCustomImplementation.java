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
 * // (jsl/ActionGroupTest/ActionGroupTest/PlanetTransfer/createChaosForInstance)/CreateEmptyOperationBody
 * 
 * Usage:
 *  1. Rename this file from CreateChaosForInstanceCustomImplementation.java.default to CreateChaosForInstanceCustomImplementation.java
 *  2. Implement method
 *  3. To ignore the generation of CreateChaosForInstanceCustomImplementation.java.default file, put it to .generator-ignore file
 *  4. To inject dao, import @org.osgi.service.component.annotations.* package and use @Reference annotation
 */
@org.osgi.service.component.annotations.Component(immediate = true, service = hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.operation.actiongrouptest.actiongrouptest.planettransfer.CreateChaosForInstance.class)
public class CreateChaosForInstanceCustomImplementation implements hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.operation.actiongrouptest.actiongrouptest.planettransfer.CreateChaosForInstance {

    @Override
    public hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.entropy.Entropy apply(hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.planettransfer.PlanetTransfer _this, hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.magicwand.MagicWand magic) throws hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.divisionbyzerobythorhammer.DivisionByZeroByThorHammerException, hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.stackoverflowinbigbang.StackOverflowInBigBangException {
        if (magic.getPerform() == null) {
            return Entropy.builder()
                    .withOhh("Test")
                    .build();
        } else if (magic.getPerform().get() == GenesysType.StackOverflowInBingBang) {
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
        return null;
    }

}


