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

/**
 * 
 * 
 * // (jsl/ActionGroupTest/ActionGroupTest/PlanetTransfer/destroyLife)/CreateEmptyOperationBody
 * 
 * Usage:
 *  1. Rename this file from DestroyLifeCustomImplementation.java.default to DestroyLifeCustomImplementation.java
 *  2. Implement method
 *  3. To ignore the generation of DestroyLifeCustomImplementation.java.default file, put it to .generator-ignore file
 *  4. To inject dao, import @org.osgi.service.component.annotations.* package and use @Reference annotation
 */
@org.osgi.service.component.annotations.Component(immediate = true, service = hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.operation.actiongrouptest.actiongrouptest.planettransfer.DestroyLife.class)
public class DestroyLifeCustomImplementation implements hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.operation.actiongrouptest.actiongrouptest.planettransfer.DestroyLife {

    @Override
    public void accept(hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.planettransfer.PlanetTransfer _this)  {
        throw new java.lang.UnsupportedOperationException("Operation not implemented: hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.osgi.actiongrouptest.actiongrouptest.planettransfer.DestroyLifeExchangeFunctionsComponent");
    }

}
