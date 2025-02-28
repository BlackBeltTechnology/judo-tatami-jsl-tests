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

    @Override
    public void accept(hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.creaturetransfer.CreatureTransfer _this, hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.api.actiongrouptest.actiongrouptest.messagetransfer.MessageTransfer message)  {
        throw new java.lang.UnsupportedOperationException("Operation not implemented: hu.blackbelt.judo.tatami.jsl.itests.actiongrouptest.osgi.actiongrouptest.actiongrouptest.creaturetransfer.TalkToGodExchangeFunctionsComponent");
    }

}
