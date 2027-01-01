## Context

Part of feature: **karaf45-jakarta-runtime**

## Upstream Changes

## Upstream Module Changes

### cxf-jaxrs-application-manager

**API Surface:**

- `src/main/java/hu/blackbelt/jaxrs/CxfServerManager.java: public void startApplication(final Long applicationId, final Application application, final Bundle registeringBundle, final List<Object> providers)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: public class BundleDelegatingClassLoader extends ClassLoader`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/BundleDelegatingClassLoader.java: public Bundle getBundle()`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: public void bundleChanged(BundleEvent event)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: public Object load(ClassLoader cl, Bus b)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CXFExtensionBundleListener.java: public Extension cloneNoObject()`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CxfOsgiActivator.java: public class CxfOsgiActivator implements BundleActivator`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CxfOsgiActivator.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CxfOsgiActivator.java: public void start(BundleContext context)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CxfOsgiActivator.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/CxfOsgiActivator.java: public void stop(BundleContext context)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: public void removedService(ServiceReference<HttpService> reference, HttpService service)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: public void modifiedService(ServiceReference<HttpService> reference, HttpService service)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/HttpServiceTrackerCust.java: public HttpService addingService(ServiceReference<HttpService> reference)`

- `src/main/java/hu/blackbelt/jaxrs/osgi/ServletExporter.java: @Override`

- `src/main/java/hu/blackbelt/jaxrs/osgi/ServletExporter.java: public void updated(Dictionary properties) throws ConfigurationException`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public class CxfServerManagerTest`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public void setUp() throws Exception`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: @Override`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public Bus getBus()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public void tearDown()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public void usesBundleThatRegisteredTheApplication()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public void usesBundleOfApplicationClassWhenServiceIsAlreadyUnregistered()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public void keepsBundleOnRestart()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: @Override`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: @Override`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public Map<String, Object> getProperties()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public String get()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: @Override`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: public Bundle getBundle()`

- `src/test/java/hu/blackbelt/jaxrs/CxfServerManagerTest.java: @Override`


**Files changed:** 27

- `AGENTS.md`

- `CHANGELOG.md`

- `README.md`

- `examples/echo/Echo.java`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/application-management/spec.md`

- `.../specs/cxf-server/spec.md`

- `.../specs/providers/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`

- `.../hu/blackbelt/jaxrs/ApplicationManager.java`

- `.../java/hu/blackbelt/jaxrs/ApplicationStore.java`

- `.../java/hu/blackbelt/jaxrs/CxfServerManager.java`

- `.../java/hu/blackbelt/jaxrs/ServerManager.java`

- `.../hu/blackbelt/jaxrs/SharedProviderStore.java`

- `.../jaxrs/application/BasicApplication.java`

- `.../jaxrs/osgi/BundleDelegatingClassLoader.java`


### karaf-features


**Files changed:** 20

- `AGENTS.md`

- `karaf-features-apache-arrow/pom.xml`

- `.../src/main/feature/feature.xml`

- `karaf-features-common/pom.xml`

- `karaf-features-common/src/main/feature/feature.xml`

- `karaf-features-eclipse-emf/pom.xml`

- `karaf-features-google/pom.xml`

- `karaf-features-google/src/main/feature/feature.xml`

- `karaf-features-jackson/pom.xml`

- `.../src/main/feature/feature.xml`

- `karaf-features-jasperreports/pom.xml`

- `karaf-features-jxls/pom.xml`

- `.../src/main/feature/feature.xml`

- `karaf-features-xdocreport/pom.xml`

- `.../src/main/feature/feature.xml`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`


### mapper


**Files changed:** 10

- `AGENTS.md`

- `README.md`

- `.../blackbelt/mapper/itest/CoercerServiceTest.java`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../karaf45-jakarta-runtime/specs/features/spec.md`

- `.../specs/mapper-itest/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`


### openapi-generator-cxf-jaxrs-client-osgi-ds

**API Surface:**

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public class JakartaOutputTest`

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public static final TemporaryFolder OUTPUT = new TemporaryFolder()`

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public static void generate()`

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public void generatedFilesDoNotUseOldApis()`

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public void generatedCodeUsesJakarta()`

- `src/test/java/hu/blackbelt/openapi/JakartaOutputTest.java: public void generatedPomTargetsCxf4()`


**Files changed:** 17

- `AGENTS.md`

- `README.md`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../karaf45-jakarta-runtime/specs/codegen/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`

- `.../codegen/JavaCXFClientOsgiDsCodegen.java`

- `.../resources/JavaJaxRS/cxf/osgi/ds/api.mustache`

- `.../JavaJaxRS/cxf/osgi/ds/api_test.mustache`

- `.../resources/JavaJaxRS/cxf/osgi/ds/model.mustache`

- `.../cxf/osgi/ds/modelServiceActivator.mustache`

- `.../resources/JavaJaxRS/cxf/osgi/ds/pojo.mustache`

- `.../resources/JavaJaxRS/cxf/osgi/ds/pom.mustache`

- `.../hu/blackbelt/openapi/JakartaOutputTest.java`


### osgi-asciidoc-converter


**Files changed:** 8

- `AGENTS.md`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../karaf45-jakarta-runtime/specs/itest/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`


### osgi-configuration-mapper

**API Surface:**

- `src/test/java/hu/blackbelt/configuration/mapper/DefaultTemplatedConfigSetTest.java: public void init() throws IOException, InvalidSyntaxException, InterruptedException`


**Files changed:** 12

- `AGENTS.md`

- `CONTRIBUTING.md`

- `README.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/configuration-mapper/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`

- `src/main/bindings/SkipElementProperties.xjc`

- `.../OsgiTemplatedConfigurationSetHandler.java`

- `.../mapper/DefaultTemplatedConfigSetTest.java`


### java-embedded-compiler


**Files changed:** 22

- `AGENTS.md`

- `CONTRIBUTING.md`

- `README.md`

- `java-embedded-compiler-ecj/pom.xml`

- `.../compiler/ecj/EclipseCompilerUtilTest.java`

- `.../rest/northwind/services/CategoryInfo.java`

- `.../rest/northwind/services/CategoryInfo.java`

- `.../src/test/resources/jakarta.ws.rs-api-4.0.0.jar`

- `.../src/test/resources/javax.ws.rs-api-2.1.1.jar`

- `java-embedded-compiler-jdt/pom.xml`

- `.../api/filemanager/JdtCompilerUtilTest.java`

- `.../rest/northwind/services/CategoryInfo.java`

- `.../rest/northwind/services/CategoryInfo.java`

- `.../src/test/resources/jakarta.ws.rs-api-4.0.0.jar`

- `.../src/test/resources/javax.ws.rs-api-2.1.1.jar`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/integration-tests/spec.md`


### osgi-email


**Files changed:** 14

- `AGENTS.md`

- `README.md`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/integration-tests/spec.md`

- `.../specs/karaf-features/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `osgi-email-itest/pom.xml`

- `.../src/test/resources/test-features.xml`

- `osgi-email-karaf-features/pom.xml`

- `.../src/main/feature/feature.xml`

- `pom.xml`


### judo-meta-jql


**Files changed:** 8

- `AGENTS.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/osgi-itest/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-jsl


**Files changed:** 7

- `AGENTS.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-zeta


**Files changed:** 12

- `AGENTS.md`

- `README.md`

- `docs/validation/architecture/overview.md`

- `docs/validation/reference/troubleshooting.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `.../java/hu/blackbelt/judo/zeta/itest/AGENTS.md`

- `osgi-itest/src/test/resources/AGENTS.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### osgi-filestore

**API Surface:**

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: @Override`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: public String getCharacterEncoding()`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: @Override`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: public String getContentType()`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: @Override`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: public int getContentLength()`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: @Override`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: public long contentLength()`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: @Override`

- `filestore-servlet/src/main/java/hu/blackbelt/osgi/filestore/servlet/JakartaUploadContext.java: public InputStream getInputStream() throws IOException`

- `filestore-servlet/src/test/java/hu/blackbelt/osgi/filestore/servlet/MultipartLimitsTest.java: @Override`

- `filestore-servlet/src/test/java/hu/blackbelt/osgi/filestore/servlet/MultipartLimitsTest.java: public boolean isFinished()`

- `filestore-servlet/src/test/java/hu/blackbelt/osgi/filestore/servlet/MultipartLimitsTest.java: @Override`

- `filestore-servlet/src/test/java/hu/blackbelt/osgi/filestore/servlet/MultipartLimitsTest.java: public boolean isReady()`

- `filestore-servlet/src/test/java/hu/blackbelt/osgi/filestore/servlet/MultipartLimitsTest.java: @Override`

- `filestore-servlet/src/test/java/hu/blackbelt/osgi/filestore/servlet/MultipartLimitsTest.java: public void setReadListener(final ReadListener listener)`


**Files changed:** 25

- `AGENTS.md`

- `filestore-itest/pom.xml`

- `.../osgi/filestore/itest/FilestoreTest.java`

- `filestore-servlet/pom.xml`

- `.../hu/blackbelt/osgi/filestore/servlet/AGENTS.md`

- `.../filestore/servlet/AbstractUploadListener.java`

- `.../osgi/filestore/servlet/DownloadServlet.java`

- `.../filestore/servlet/JakartaUploadContext.java`

- `.../osgi/filestore/servlet/UploadAction.java`

- `.../osgi/filestore/servlet/UploadListener.java`

- `.../osgi/filestore/servlet/UploadServlet.java`

- `.../osgi/filestore/servlet/UploadUtils.java`

- `.../filestore/servlet/utils/CorsProcessor.java`

- `.../osgi/filestore/servlet/BlankTokenTest.java`

- `.../filestore/servlet/MultipartLimitsTest.java`

- `.../servlet/ServletConfigurationWarningTest.java`

- `.../osgi/filestore/servlet/WithoutOsgiTest.java`

- `.../filestore/servlet/utils/CorsProcessorTest.java`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`


### judo-meta-asm


**Files changed:** 10

- `.github/CIFLOW.md`

- `AGENTS.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `openspec/project.md`

- `osgi-itest/src/test/resources/AGENTS.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-esm


**Files changed:** 10

- `AGENTS.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/esm-osgi-runtime/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `openspec/project.md`

- `osgi-itest/src/test/resources/AGENTS.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-jcl


**Files changed:** 8

- `AGENTS.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/osgi-itest/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-keycloak


**Files changed:** 11

- `AGENTS.md`

- `README.md`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `openspec/project.md`

- `osgi-itest/src/test/resources/AGENTS.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-liquibase


**Files changed:** 9

- `AGENTS.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `openspec/project.md`

- `osgi-itest/pom.xml`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-measure


**Files changed:** 12

- `AGENTS.md`

- `model-test/src/test/resources/AGENTS.md`

- `model-test/src/test/resources/test-features.xml`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/measure-osgi/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `openspec/project.md`

- `osgi-itest/pom.xml`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-psm


**Files changed:** 8

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `osgi-itest/pom.xml`

- `osgi-itest/src/test/resources/AGENTS.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-query


**Files changed:** 11

- `AGENTS.md`

- `CONTRIBUTING.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/osgi-bundle/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `openspec/project.md`

- `osgi-itest/src/test/resources/AGENTS.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-rdbms


**Files changed:** 8

- `AGENTS.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `openspec/project.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-ui


**Files changed:** 11

- `AGENTS.md`

- `README.md`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/osgi-itest/spec.md`

- `.../specs/runtime/osgi-and-cli/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-expression

**API Surface:**

- `osgi-itest/src/test/java/hu/blackbelt/judo/meta/expression/osgi/itest/KarafFeatureProvider.java: public static final String KARAF_VERSION = "4.5.1"`


**Files changed:** 10

- `AGENTS.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../karaf45-jakarta-runtime/specs/osgi/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `.../osgi/itest/KarafFeatureProvider.java`

- `osgi-itest/src/test/resources/AGENTS.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-expression-asm

**API Surface:**

- `osgi-itest/src/test/java/hu/blackbelt/judo/meta/expression/asm/osgi/itest/KarafFeatureProvider.java: public static final String KARAF_VERSION = "4.5.1"`


**Files changed:** 9

- `AGENTS.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `.../asm/osgi/itest/KarafFeatureProvider.java`

- `osgi-itest/src/test/resources/AGENTS.md`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-expression-esm

**API Surface:**

- `osgi-itest/src/test/java/hu/blackbelt/judo/meta/expression/esm/osgi/itest/KarafFeatureProvider.java: public static final String KARAF_VERSION = "4.5.1"`


**Files changed:** 10

- `AGENTS.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/osgi-itest/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `openspec/project.md`

- `.../esm/osgi/itest/KarafFeatureProvider.java`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-meta-expression-psm

**API Surface:**

- `osgi-itest/src/test/java/hu/blackbelt/judo/meta/expression/psm/osgi/itest/KarafFeatureProvider.java: public static final String KARAF_VERSION = "4.5.1"`


**Files changed:** 12

- `AGENTS.md`

- `README.md`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/osgi-itest/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `openspec/project.md`

- `.../psm/osgi/itest/KarafFeatureProvider.java`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-psm-generator-jaxrs


**Files changed:** 19

- `AGENTS.md`

- `README.md`

- `.../main/resources/rest/api/rest.service.java.hbs`

- `.../rest/api/rest.service.operation.fragment.hbs`

- `.../rest/guice/guice-rest-provider.java.hbs`

- `.../rest/impl/application.config.impl.java.hbs`

- `.../resources/rest/impl/rest.service.impl.java.hbs`

- `.../main/resources/rest/impl/rest.utils.java.hbs`

- `.../rest/osgi/application.config.osgi.java.hbs`

- `judo-psm-generator-jaxrs-test/pom.xml`

- `.../generator/psm/jaxrs/test/CacheControlTest.java`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../karaf45-jakarta-runtime/specs/api/spec.md`

- `.../karaf45-jakarta-runtime/specs/guice/spec.md`

- `.../karaf45-jakarta-runtime/specs/osgi/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`


### judo-meta-script

**API Surface:**

- `osgi-itest/src/test/java/hu/blackbelt/judo/meta/script/osgi/itest/KarafFeatureProvider.java: public static final String KARAF_VERSION = "4.5.1"`


**Files changed:** 10

- `AGENTS.md`

- `README.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/osgi-itest/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `.../script/osgi/itest/KarafFeatureProvider.java`

- `osgi-itest/src/test/resources/test-features.xml`

- `pom.xml`


### judo-rdbms-schema


**Files changed:** 7

- `.../testupdateaction-backend/pom.xml`

- `.../judo/rdbms/schema/test/fixtures/AGENTS.md`

- `.../test/fixtures/RdbmsDatasourceFixture.java`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`


### judo-tatami-client


**Files changed:** 7

- `AGENTS.md`

- `.../pom.xml`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`


### judo-runtime-core

**API Surface:**

- `judo-runtime-core-guice-cxf/src/main/java/hu/blackbelt/judo/runtime/core/jaxrs/cxf/server/guice/providers/JacksonJaxbJsonProviderProvider.java: public class JacksonJaxbJsonProviderProvider implements Provider<JacksonXmlBindJsonProvider>`

- `judo-runtime-core-guice-cxf/src/main/java/hu/blackbelt/judo/runtime/core/jaxrs/cxf/server/guice/providers/JacksonJaxbJsonProviderProvider.java: public JacksonXmlBindJsonProvider get()`


**Files changed:** 59

- `AGENTS.md`

- `README.md`

- `judo-runtime-core-dao-rdbms-liquibase/pom.xml`

- `judo-runtime-core-guice-cxf/agent-docs/README.md`

- `judo-runtime-core-guice-cxf/pom.xml`

- `.../jaxrs/cxf/server/guice/providers/AGENTS.md`

- `.../guice/providers/CxfJaxrsServerProvider.java`

- `.../providers/JacksonJaxbJsonProviderProvider.java`

- `.../judo/runtime/core/guice/CalcApplication.java`

- `.../judo/runtime/core/guice/CalcModule.java`

- `.../judo/runtime/core/guice/CalcService.java`

- `.../core/guice/JudoCxfModuleProvidersTest.java`

- `judo-runtime-core-guice-filestore/pom.xml`

- `.../judo/runtime/core/filestore/guice/AGENTS.md`

- `.../core/filestore/guice/FileStoreServlets.java`

- `judo-runtime-core-guice-jetty/pom.xml`

- `.../runtime/core/jetty/guice/JettyContainer.java`

- `.../core/jetty/guice/JettyContainer.java.AGENTS.md`

- `.../jetty/guice/JettyContainerLifecycleTest.java`

- `judo-runtime-core-guice-keycloak/pom.xml`


### judo-tatami


**Files changed:** 13

- `AGENTS.md`

- `judo-tatami-karaf-features/pom.xml`

- `.../src/main/feature/feature.xml`

- `judo-tatami-osgi-itest/AGENTS.md`

- `.../osgi/itest/TransformationModeKarafITest.java`

- `.../src/test/resources/test-features.xml`

- `llms.txt`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/karaf-features/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`


### judo-esm-fullstack-project-template


**Files changed:** 32

- `README.md`

- `.../AGENTS.md`

- `.../src/main/resources/README.adoc.hbs`

- `.../src/main/resources/karaf-features/pom.xml.hbs`

- `.../src/main/resources/karaf-offline/pom.xml.hbs`

- `.../src/main/resources/pom.xml.hbs`

- `.../src/main/resources/rest/pom.xml.hbs`

- `.../src/main/resources/README.adoc.hbs`

- `judo-esm-fullstack-project-template-test/AGENTS.md`

- `judo-esm-fullstack-project-template-test/pom.xml`

- `.../judo/esm/fullstack/project/test/AGENTS.md`

- `.../project/test/BaselineAllowListTest.java`

- `.../fullstack/project/test/JakartaRuntimeTest.java`

- `.../northwind-launcher/karaf-features/pom.xml`

- `.../northwind-launcher/karaf-offline/pom.xml`

- `.../baseline-pipeline/northwind-launcher/pom.xml`

- `.../northwind-launcher/rest/pom.xml`

- `.../root/application/karaf-features/pom.xml`

- `.../root/application/karaf-offline/pom.xml`

- `.../baseline-pipeline/root/application/pom.xml`


### judo-platform

**API Surface:**

- `judo-platform-itest/src/test/java/hu/blackbelt/runtime/judo/platform/itest/start/PlatformStartKarafTest.java: public class PlatformStartKarafTest`

- `judo-platform-itest/src/test/java/hu/blackbelt/runtime/judo/platform/itest/start/PlatformStartKarafTest.java: public void t01_everyBundleIsResolvedAndStarted() throws Exception`

- `judo-platform-itest/src/test/java/hu/blackbelt/runtime/judo/platform/itest/start/PlatformStartKarafTest.java: public void t02_mandatoryComponentsAreActive() throws Exception`

- `judo-platform-itest/src/test/java/hu/blackbelt/runtime/judo/platform/itest/start/PlatformStartKarafTest.java: public void t03_healthCheckAnswers() throws Exception`

- `judo-platform-services/judo-services-transaction-itest/src/test/java/hu/blackbelt/judo/services/itest/KarafFeatureProvider.java: public static final String KARAF_VERSION = "4.5.1"`


**Files changed:** 57

- `AGENTS.md`

- `README.md`

- `.../blackbelt/judo/platform/configuraton/AGENTS.md`

- `.../PlatformTemplatedConfigSetTest.java`

- `.../src/main/resources/pom-template.xml`

- `.../judo/platform/itest/persistence/AGENTS.md`

- `.../persistence/SchemaCompatibilityKarafTest.java`

- `.../runtime/judo/platform/itest/query/AGENTS.md`

- `.../itest/query/PersistedQueryModelKarafTest.java`

- `.../runtime/judo/platform/itest/start/AGENTS.md`

- `.../itest/start/PlatformStartKarafTest.java`

- `judo-platform-itest/standalone-integration-test.py`

- `judo-platform-itest/standalone/pom.xml`

- `judo-platform-karaf-features/pom.xml`

- `.../src/main/feature/feature-sdk.xml`

- `.../src/main/feature/feature.xml`

- `.../src/main/feature/feature.xml.AGENTS.md`

- `judo-platform-karaf-offline/pom.xml`

- `judo-platform-northwind-esm-rest/pom.xml`

- `judo-platform-northwind-psm-rest/pom.xml`


### judo-runtime-core-esm-itest


**Files changed:** 6

- `AGENTS.md`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`


### judo-documentation


**Files changed:** 12

- `AGENTS.md`

- `.../ROOT/attachments/migration/convert-jakarta.py`

- `docs/modules/ROOT/nav.adoc`

- `.../06_karaf45_jakarta_migration.adoc`

- `docs/modules/ROOT/pages/developer-guide/AGENTS.md`

- `.../backend/06_rest_customization.adoc`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/jakarta-migration-guide/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`


### judo-jsl-fullstack-karaf-project-template


**Files changed:** 14

- `AGENTS.md`

- `.../AGENTS.md`

- `.../src/main/resources/karaf-features/pom.xml.hbs`

- `.../src/main/resources/karaf-offline/pom.xml.hbs`

- `.../src/main/resources/pom.xml.hbs`

- `.../src/main/resources/rest/pom.xml.hbs`

- `.../AGENTS.md`

- `.../karaf/project/test/JakartaRuntimeTest.java`

- `.../changes/karaf45-jakarta-runtime/.openspec.yaml`

- `openspec/changes/karaf45-jakarta-runtime/design.md`

- `.../changes/karaf45-jakarta-runtime/proposal.md`

- `.../specs/application-templates/spec.md`

- `openspec/changes/karaf45-jakarta-runtime/tasks.md`

- `pom.xml`



## Module: judo-tatami-jsl-tests

### Module Architecture (from AGENTS.md)

# judo-tatami-jsl-tests — module agent doctrine

## Module purpose

`judo-tatami-jsl-tests` is the **JSL-front-end proof of the Tatami chain**: it
takes a model written in the JSL textual DSL (`models/<Name>/src/main/model/*.jsl`
— entities, typed value declarations, `widget` bindings, enums, actors), runs
the `judo-tatami-jsl` transformation chain over it (JSL → PSM → ASM / RDBMS /
expression / OpenAPI / SDK on the server side, JSL → UI model → React frontend
on the client side), assembles the result into a Karaf feature and Docker
image, boots it against Keycloak, and drives the running frontend with
Playwright. What is under test is the whole chain from textual model to running
application, not any single class.

The current fixture is `ActionGroupTest` with one test actor
(`ActionGroupTest::God`, `playwrightTest: true`) — a deliberately small model
that exercises action grouping on the generated UI end to end. A failure here
means either the JSL parser/metamodel, one of the downstream transformations,
or one of the generators emitted something the previous revision did not; the
narrow fixture is what makes that fault localisable.

**Difference from `judo-tatami-tests`:** identical intent, different model front
end. `judo-tatami-tests` drives the *same* downstream transformations from
graphically authored ESM models (`.model` + Sirius `.aird`) across ~28 fixtures;
this repo drives them from JSL text. JSL also carries UI intent directly
(`widget` declarations in the model source), so this reactor is the one that
proves the JSL→UI path, where `judo-tatami-tests` proves the ESM→UI (`esm2ui`)
path. A break in exactly one of the two localises the fault to that front end;
a break in both points at the shared core.

The repo is, secondarily, **a generator of itself**: `test-models.yaml` plus the
Handlebars template bundle expand into the model POMs, GitHub workflows, Karaf
feature descriptors and shell scripts committed here. Generated files carry an
XML/HTML marker comment naming their factory expression, path expression and
template — hand-editing one is a defect; edit the registry or the template and
run `./regenerate-project.sh`.

**Repository:** BlackBeltTechnology/judo-tatami-jsl-tests ·
**License:** EPL-2.0 · **Java:** 21 (Zulu, via SDKMAN) ·
**Build:** Maven wrapper (`./mvnw`, Maven 3.9.4; `regenerate-project.sh` and the reference `judo.sh` default to `mvnd`, `JUDO_MVN=mvnw` selects the wrapper), `${revision}` = `1.0.0-SNAPSHOT` ·
**Package namespace:** `hu.blackbelt.judo.tatami.jsl.itests.*`.

## Reactor map

The root `pom.xml` declares **no unconditional `<modules>`** — every reactor
entry is activated exclusively by a profile property, so a plain `./mvnw install`
builds the parent alone.

<modules>
  <!-- profile: generator-modules  (-DgeneratorCompile=true) -->
  <module>generator-engine</module>
  <module>generator-maven-plugin</module>
  <module>generator-template</module>
  <!-- profile: models  (-Dmodels=true) -->
  <module>models</module>
  <!-- profile: e2e  (-De2e=true) -->
  <module>e2e</module>
  <!-- profile: dist  (-Ddist=true) -->
  <module>karaf-features</module>
  <module>karaf-offline</module>
  <module>docker</module>
</modules>

| Module | Profile | What it contributes |
|---|---|---|
| `generator-engine` | `generator-modules` | Decides what files this repository contains. `TatamiTestModelGenerator` reads `TestModels`/`Model`/`Actor` from the YAML registry, evaluates the SpEL `factoryExpression`/`pathExpression` of each template entry, renders Handlebars, and writes output asynchronously through `CompletableFuture`; `TatamiTestsModelGeneratorParameter` carries the run configuration. |
| `generator-maven-plugin` | `generator-modules` | Makes the engine runnable from a build. `TatamiTestsProjectGenerateMojo` (goal `generate`) and `TatamiTestsProjectCalculateChecksumMojo` (goal `checksum`) extend `AbstractTatamiTestsProjectMojo`; the plugin resolves template artifacts through Eclipse Aether and discovers `@TemplateHelper`/`@ContextAccessor` contributions by classpath scan. The checksum goal is what detects a generated file drifting from its template. |
| `generator-template` | `generator-modules` | The template bundle: `tatami-tests.yaml` indexes the template entries defining every generated file, alongside `.hbs` sources for model POMs, `judo.sh`/`judo.properties`/`judo-karaf.env`, Karaf `feature.xml`, and the `build.yml`/`playwright-e2e.yml` CI workflows. `ModelHelper` supplies the name transformations templates call; `StoredVariableHelper` carries per-thread context across the parallel generation run. |
| `models` | `models` | Aggregator over the JSL fixture projects (currently `ActionGroupTest`). Each holds the JSL source under `src/main/model/`, its `judo.properties`/`judo.sh`/`judo-karaf.env` runtime configuration, a `generator-overrides/` slot, and the generated `application/` tree (backend, React frontend per actor, Karaf features). This is where the transformation chain is actually executed. |
| `e2e` | `e2e` | Playwright end-to-end execution for models flagged `playwrightTest: true`, per actor flagged `testActor: true`. Built only under `-De2e=true`; the tree is materialised by the generation/CI flow rather than tracked at rest. |
| `karaf-features` | `dist` | Aggregates the OSGi bundles produced across the models into Karaf feature descriptors — the single install unit for a container. |
| `karaf-offline` | `dist` | Offline Karaf assembly with features pre-provisioned and runtime config (`org.ops4j.pax.logging.cfg`, `users.properties`) baked in, so a test run is reproducible without network resolution. |
| `docker` | `dist` | Packages that Karaf assembly as a container image — the artifact CI and manual test environments boot. |

## Build Commands

```bash
# Full regeneration (recommended for first-time setup)
./regenerate-project.sh

# Build generator modules only
./mvnw -DgeneratorCompile=true clean install

# Regenerate model POMs, karaf features, and GitHub Actions workflows
./mvnw -DmodulesGeneration=true install

# Build model projects (JSL compilation + application generation)
./mvnw -Dmodels=true install

# Run E2E tests
./mvnw -De2e=true install

# Build Karaf/Docker distributions
./mvnw -Ddist=true install

# Skip tests during any build
./mvnw install -DskipTests
```

All builds run through the Maven wrapper (`./mvnw`); `regenerate-project.sh`
defaults to `mvnd` (falls back to `./mvnw` with one notice when mvnd is not available; `JUDO_MVN=mvnw` selects the wrapper,
`JUDO_MVN=mvnd` requires mvnd, anything else is rejected; `JUDO_SDKMAN=0` skips `sdk env`; changes project-local-toolchain, mvnd-default). `models/<Name>/prepare-test.sh`
prepares a single model project for a test run.

### Maven Profiles

| Profile | Activation | Modules Included |
|---------|-----------|-----------------|
| `generator-modules` | `-DgeneratorCompile=true` | generator-engine, generator-maven-plugin, generator-template |
| `model-modules` | `-DmodulesGeneration=true` | Runs generator plugin to regenerate project structure |
| `models` | `-Dmodels=true` | models/ |
| `e2e` | `-De2e=true` | e2e/ |
| `dist` | `-Ddist=true` | karaf-features, karaf-offline, docker |
| `generate-checksum` | Default (unless `-Dignore_checksum=true`) | Produces artifact checksums (CSV + XML) |
| `sign-artifacts` | Manual | GPG signing via sign-maven-plugin |
| `release-judong` | Manual | Deploy to Judong Nexus |
| `release-central` | Manual | Deploy to Maven Central (Sonatype OSSRH) |
| `release-dummy` | Manual | Deploy to `/tmp/` (testing) |
| `generate-github-asciidoc-diagrams` | Manual | Generate diagrams from AsciiDoc sources |
| `update-source-code-license` | Manual | Update EPL-2.0 license headers |

## Technology stack

### Core technologies
- **Java 21** — compilation target, module opens configured in `.mvn/jvm.config`
- **Handlebars 4.4.0** (via jknack) — template engine for `.hbs` files
- **Spring Expression Language 5.0.0** — expressions in YAML descriptors (`factoryExpression`, `pathExpression`)
- **Jackson 2.17.2** (YAML) — deserialization of `test-models.yaml` and template configs
- **Lombok 1.18.48** — `@Builder`, `@Getter`, `@Setter`, `@Slf4j` throughout
- **Apache Karaf 4.4.7** — OSGi runtime and feature assembly
- **Keycloak 23.0** — authentication for test deployments

### Build & quality
- **Maven 3.9.4** via the wrapper (`./mvnw`)
- **Maven Daemon (mvnd)** default of `regenerate-project.sh` and the reference `judo.sh` (pinned in `.sdkmanrc`); `JUDO_MVN=mvnw` switches to `./mvnw`, which is also the fallback when mvnd is missing
- **flatten-maven-plugin 1.5.0** — CI-friendly POM resolution using `${revision}`
- **maven-bundle-plugin 5.1.9** — OSGi bundle generation
- **checksum-maven-plugin 1.10** — artifact integrity verification
- **Playwright** (TypeScript) — E2E browser testing
- **JUDO Generator Commons** — `@TemplateHelper`, `@ContextAccessor` annotations, classpath scanning

### Key JUDO dependencies
- `judo-meta-jsl` — JSL metamodel
- `judo-tatami-jsl` — JSL-to-PSM transformation
- `judo-platform` — runtime platform
- `judo-ui-react-template` — React frontend generation
- `judo-ui-e2e-template` — E2E test scaffolding
- `judo-generator-commons` — generator framework (helpers, value resolvers)
- `epsilon-runtime` — model-to-text transformation engine

## Architecture pointers

- `test-models.yaml` is the central registry: every model, its actors, and the
  `testActor` / `playwrightTest` flags that decide which E2E jobs are generated.
- The root `pom.xml` is the aggregator: `${revision}` versioning, every pinned
  JUDO dependency version, and all profiles above. It carries no unconditional
  `<modules>`.
- `generator-template/src/main/resources/tatami-tests.yaml` is the template
  descriptor enumerating every generated file.
- Toolchain pinning: `.sdkmanrc` pins the JDK (21.0.4-zulu; the reference
  projects pin their own 21.0.7-zulu) and mvnd (1.0.2), never a Maven (that is `./mvnw`); JVM settings (1–2 GB heap, Java 21 module opens) in
  `.mvn/jvm.config`; wagon extensions (file + WebDAV) in `.mvn/extensions.xml`.
- `regenerate-project.sh` builds the generator, runs generation, and copies the
  output back over the repo root.
- CI workflows under `.github/workflows/` are partially generated from the
  templates in `generator-template/src/main/resources/github/workflows/`.
- [README.md](README.md) — overview, build commands, pipeline diagrams.
- [generator-maven-plugin/README.md](generator-maven-plugin/README.md) — plugin configuration, template descriptor format, override mechanism.
- [.github/CIFLOW.md](.github/CIFLOW.md) — CI/CD orchestration, branching strategy, version numbering.

## Development environment

**Required:**
- Java 21 JDK (install via `sdk env` if using SDKMAN)
- No global Maven: use `./mvnw` by hand; scripts (`regenerate-project.sh`, `judo.sh`) use mvnd by default (`JUDO_MVN=mvnw` switches)
- Node.js 18+ and pnpm 8+ (for frontend and E2E tests)

**Recommended:**
- SDKMAN for automatic SDK management (`.sdkmanrc` in repo root)
- Docker for local deployment testing

## Git workflow

- **Main branch:** `develop` · **Release branch:** `master` (latest released sources)
- **Versioning:** `${revision}` = `1.0.0-SNAPSHOT`, resolved by flatten-maven-plugin for CI
- **Branching model:** GitFlow — `feature/`, `release/`, `bugfix/`, `support/`, `hotfix/`
- **Commit rule:** every commit must reference a JIRA ticket (`JNG-xxx`)
- **CI runner:** custom `judong` self-hosted runner
- **Artifacts:** deployed to Judong Nexus (snapshots) or Sonatype OSSRH (releases)

## Scope guard — invariants an edit must not break

1. **Generated files are marked** with XML/HTML comments containing factory
   expression, path expression, and template name — do not edit these manually.
2. **Profile-based build** — modules are NOT listed in the root POM's
   `<modules>` section. They are activated exclusively via Maven profiles
   (`-DgeneratorCompile=true`, `-Dmodels=true`, etc.). A "build passed" claim
   without the relevant `-D` switch says nothing.
3. **Template overrides work in reverse order** — the last URI in the `uris`
   list has highest priority. Use `.generator-ignore` (glob format) to prevent
   regeneration of manually edited files.
4. **Actor-based generation** — each actor (e.g. `God`, `Admin`) gets its own
   frontend, API endpoints, and E2E test scaffold. Adding an actor multiplies
   generated output.
5. **ThreadLocal context** — `StoredVariableHelper` passes template context via
   ThreadLocal because generation runs on multiple threads through
   `CompletableFuture`. Storing context anywhere else races.
6. **Package namespace is fixed:** `hu.blackbelt.judo.tatami.jsl.itests.*` for
   all modules.
7. **Lombok is used heavily** — `@Builder`, `@Getter`, `@Setter`, `@Slf4j`,
   `@AllArgsConstructor`, `@NoArgsConstructor` on model and parameter classes.
8. **Keep parity with `judo-tatami-tests`** — the two reactors exist to
   distinguish a JSL front-end fault from an ESM front-end fault. Silencing a
   failure in one instead of fixing it destroys that signal.

## Code instructions

1. First think through the problem, read the codebase for relevant files.
2. Before you make any major changes, check in with me and I will verify the plan.
3. Please every step of the way just give me a high level explanation of what changes you made.
4. Make every task and code change you do as simple as possible. We want to avoid making any massive or complex changes. Every change should impact as little code as possible. Everything is about simplicity.
5. Maintain a documentation file that describes how the architecture of the app works inside and out.
6. Never speculate about code you have not opened. If the user references a specific file, you MUST read the file before answering. Make sure to investigate and read relevant files BEFORE answering questions about the codebase. Never make any claims about code before investigating unless you are certain of the correct answer - give grounded and hallucination-free answers.
7. For implementation use TDD (Test-Driven Development): write or update tests first to define the expected behaviour, verify they fail, then write the minimal implementation to make them pass.
8. Use DRY (Don't Repeat Yourself): extract reusable logic into separate classes, utilities, or components. If the same pattern appears in multiple places, refactor it into a shared helper.

<!-- dox-doctrine -->
## Documentation Update Protocol (WRITE discipline)

Per-directory `AGENTS.md` files form a tree. Each directory `AGENTS.md` is the
per-file record for the files in that directory. This module-root `AGENTS.md`
holds doctrine + architecture pointers only — never a per-file index.

**Keep the root lean.** This file loads into every agent turn — every byte costs
tokens on every turn. A verbose root file buries the rules the model must follow
(signal dilution) and measurably degrades adherence; a lean file keeps doctrine
salient. Default assumption: your update does NOT belong in the root — route it
by the table below.

**Route every doc update by kind:**

| Kind of update | Goes in |
|---|---|
| New file in a directory, or its per-file detail / change history | Nearest directory `AGENTS.md`. Add a `` | `<basename>` | <purpose> | `` row, path-alphabetical. |
| Data flow, protocol, architecture rationale | `docs/architecture.md` or a `docs/<topic>.md` |
| End-user / developer setup | `README.md` |
| Cross-cutting rule every agent needs every turn (rare) | this module-root `AGENTS.md` |

**Read before editing (chain walk).** Before editing a file, read the nearest
`AGENTS.md` chain root→leaf so you know the file's recorded purpose, contracts,
and change history. Do not edit blind.

**Update after editing (closeout pass).** After changing a file, update its row
in the nearest directory `AGENTS.md`: find the file's row, update its purpose in
place; if absent, add it in path-alphabetical order. New directory → scaffold
its `AGENTS.md`. One row per file. The purpose carries a one-line summary, key
exported symbols, contracts/invariants, and `See change: <id>` history.

**Row style (caveman).** Short declarative fragments. Drop articles. Subject →
verb → object, present tense. One fact per row. Prefer concrete tokens (paths,
symbols, env vars) over prose. Keep identifiers verbatim.

**Size rule — split an over-large directory `AGENTS.md` file-based.** pi
auto-injects a directory `AGENTS.md` on every turn when cwd sits at/below it, so
an over-large directory `AGENTS.md` is not supported. Split it file-based: a row
exceeding the length threshold promotes to a per-file `<File>.AGENTS.md`
sidecar carrying that file's full detail (including every `See change:`). The
sidecar is pull-only — its name is not `AGENTS.md`, so pi never auto-injects it
— yet it stays search-indexed (`agents` doc_type). The directory `AGENTS.md`
keeps a one-line summary plus a `→ see `<File>.AGENTS.md`` pointer. Rows within
the threshold stay verbatim (lossless).

## Finding docs (READ discipline)

`kb_*` tools are faster and cheaper than raw search — they return a one-line
purpose + key exports per file, not raw bytes. **This fires on the ACTION, not
the intent** — before you `grep`/`rg` for a symbol, `cat`/read a file to learn
what it does, or chase an import, the kb call goes first. It fires **even
mid-task when you already know the file**; knowing the file does not exempt you.
When your reflex is the left column, run the right column instead:

| You're about to… | Do this FIRST instead |
|---|---|
| `grep -rn "SymbolName" src/` — find where a fn / type / const lives | `kb_search --doc-type agents "SymbolName"` — tree indexes key exports per file |
| `grep -rn "feature\|topic" src/` — how does X work / where's X handled | `kb_search "feature topic"` |
| `cat` / read a file just to learn its purpose before editing | `kb agents <path>` — one-line purpose + exports + change history |
| chase imports / callers across files | `kb_neighbors <path\|heading>` |
| read one doc section in full | `kb_get <path> <section>` |

**Fall-through (explicit):** if the kb call returns nothing relevant, `rg` /
source read is allowed — then add the missing directory `AGENTS.md` row per the
WRITE discipline. kb does NOT replace grep; it goes first.


## Design

## Context

The largest and riskiest step of the Java 25 work. It is done on Java 21, so that it can be released and used on its own.

## Goals / Non-Goals

**Goals:** the same application behaviour on Karaf 4.5, proven by the same tests.
**Non-Goals:** supporting `javax` and `jakarta` applications in one container.

## Decisions

**D1 One coordinated branch.** All modules move on one feature branch in rank order. Merging half of it would leave `develop` without a working platform. Pull requests merge upstream first, in one session.

**D2 Mechanical conversion first.** One commit per module contains only the scripted package change. Manual fixes follow in separate commits, so that reviewers can skip the first one. The script is `convert-jakarta.py`. Run on all 39 modules on 2026-12-30 it left two places for a manual change, and a second run changed nothing. It also removes the CXF features from `test-features.xml`: the tests of the model modules install them without need, and do not start on Karaf 4.5 with them.

**D3 Convert three APIs only.** `javax.ws.rs`, `javax.servlet` and `javax.xml.bind` become `jakarta`. The trial ran with everything else on `javax`: `annotation`, `inject`, `mail`, `json`, `validation`, `transaction`. OSGi `Import-Package` ranges, SCR descriptors, `feature.xml` files, templates (`*.hbs`) and string literals are converted too.

**D4 Old JAXB for libraries.** A library that needs `javax.xml.bind` gets it from the ServiceMix bundles, as in the trial. docx4j is the known open case (finding F13).

**D5 No maintenance of the old line.** Decided by Robert Csakany on 2026-12-30: no support for the old Karaf, so there are no maintenance branches. Published `javax` releases stay available, but get no fixes. Because of that, `develop` must stay releasable until all pull requests are ready: they are merged together, and the last release before the merge is named in the migration guide. The 16 modules whose published result changes get the next major version. The 20 script-only modules, `judo-meta-jsl`, `java-embedded-compiler` and `judo-tatami-client` change only their tests and keep their version, because a new major version of a model would force everything that uses it to be rebuilt.

**D6 JNG-6488 step 3 comes first.** Guice 6 and Guava 33 change the same Karaf features. JNG-6488 is done.

**D7 One variant.** Only the Jakarta variant is published, no `javax` twin per release. `guice-cxf` and `guice-jetty` move to CXF 4 and Jetty 12 together with the rest, coordinated with `standalone-guice-runtime`, which is developed at the same time.

**D9 What the script alone is enough for.** Tried on JDK 21 with the published versions of the other modules: 20 modules build and pass their tests after the script. In 17 of them the log confirms Karaf 4.5.1. `judo-meta-query` and `mapper` pass, but keep no Karaf log. `judo-rdbms-schema` has no test in Karaf. `osgi-email`, `judo-tatami` and `judo-meta-jsl` need more, see their module tasks.

**D10 CXF features belong to `karaf-features`.** All other feature files for third-party libraries are there. The repository is `mvn:hu.blackbelt.karaf.features/apache-cxf-features/${karaf-features-version}/xml/features`; it replaces `mvn:org.apache.cxf.karaf/apache-cxf/...` and needs `jackson-features` next to it. The feature names stay the same, but only the ones JUDO uses exist.

**D11 Branch versions.** The local build uses the snapshots of the other modules, but CI uses the versions in `pom.xml`. After each group of ranks, the `<name>-version` properties of the next modules are set to the versions published from this branch (`..._feature_JNG_6548_Karaf45Jakarta`). Otherwise their CI runs with the old `develop` versions and fails. The release after the merge replaces them.

**D8 Known start problem.** Starts of Northwind sometimes stall, also on Karaf 4.4 (JNG-6526). A stalled start is repeated and counted, not treated as a failure of this change.

## Risks / Trade-offs

- Spring stays on 5.3, which gets no free updates any more. Spring 6 needs Jakarta transactions, but Pax TransX is still `javax`.
- PostgreSQL, the reference projects, frontends and performance were not part of the trial.
- Missing `Import-Package` changes only show at runtime. Integration tests must start every feature, not only compile.
- 39 modules on one branch drift from `develop`. The branch should be short-lived.

## Batch run

JDK 21. Expect stops: this change is not mechanical everywhere.

