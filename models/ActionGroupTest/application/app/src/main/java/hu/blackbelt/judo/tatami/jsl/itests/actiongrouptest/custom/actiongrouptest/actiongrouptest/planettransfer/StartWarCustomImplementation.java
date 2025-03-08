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

import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.planet.Planet;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.planet.PlanetDao;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.planettransfer.PlanetTransfer;
import hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.operation.actiongrouptest.actiongrouptest.planettransfer.StartWar;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

/**
 * // (jsl/ActionGroupTest/ActionGroupTest/PlanetTransfer/startWar)/CreateEmptyOperationBody
 * <p>
 * Usage:
 * 1. Rename this file from StartWarCustomImplementation.java.default to StartWarCustomImplementation.java
 * 2. Implement method
 * 3. To ignore the generation of StartWarCustomImplementation.java.default file, put it to .generator-ignore file
 * 4. To inject dao, import @org.osgi.service.component.annotations.* package and use @Reference annotation
 */
@Component(immediate = true, service = StartWar.class)
public class StartWarCustomImplementation implements StartWar {

    @Reference
    PlanetDao planetDao;

    @Override
    public void accept(PlanetTransfer _this) {
        Planet planet = planetDao.getById(_this.identifier().getIdentifier()).orElseThrow();
        planet.setPeaceful(false);
        planetDao.update(planet);
    }

}
