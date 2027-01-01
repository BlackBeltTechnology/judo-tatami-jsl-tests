## ADDED Requirements

### Requirement: Aggregated Karaf modules SHALL run on Karaf 4.5
The generated `karaf-features` module and the `karaf-offline` module SHALL only use features that exist for Karaf 4.5, and SHALL contain every bundle the generated applications need, so that the offline distribution of all test models resolves and starts.

#### Scenario: Features of Karaf 4.4 are not used
- **WHEN** `karaf-features/src/main/feature/feature.xml` is generated
- **THEN** it does not contain the feature `pax-cdi-weld`
- **AND** Spring comes from the `features-spring-legacy` repository of `judo-platform-karaf-features`, not from the `spring-legacy` repository of Karaf

#### Scenario: REST bundles resolve
- **WHEN** the REST bundle of a test model is generated with OpenAPI annotations
- **THEN** the aggregated prototype feature contains the `swagger-annotations` bundle

#### Scenario: Old JAXB is not offered by the system bundle
- **WHEN** the offline distribution is built with `-Ddist=true`
- **THEN** its `etc/jre.properties` does not list the `javax.xml.bind` packages

#### Scenario: Offline distribution writes its log
- **WHEN** the offline distribution is started
- **THEN** Log4j accepts `etc/org.ops4j.pax.logging.cfg` and `data/log/karaf.log` contains the messages of the bundles
