package hu.blackbelt.judo.tatami.jsl.itests.template;

import static hu.blackbelt.judo.tatami.jsl.itests.template.ToolchainTestSupport.TEMPLATE_DIR;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Static check of the product-test reference projects (change project-local-toolchain, JNG-6469, test-plan TP-70):
 * the regenerated root of every project under {@code models/} satisfies the toolchain contract of the JSL fullstack
 * template, and the defaults this generator-template duplicates equal the defaults of that template.
 */
class ToolchainContractTest {

    private static final List<String> TOOLCHAIN_FILES = List.of(
            "mvnw", "mvnw.cmd", ".mvn/wrapper/maven-wrapper.properties", "pnpmw", "pnpmw.cmd", ".gitattributes",
            ".sdkmanrc");

    /** Template -> default pairs that must agree with the JSL template: helper method, JSL constant. */
    private static final Map<String, String> DEFAULTS = Map.of(
            "toolchainMavenVersion", "DEFAULT_MAVEN_VERSION",
            "toolchainMavenRepoUrl", "DEFAULT_MAVEN_REPO_URL",
            "toolchainNodeVersion", "DEFAULT_NODE_VERSION",
            "toolchainPnpmVersion", "DEFAULT_PNPM_VERSION",
            "toolchainFrontendPluginVersion", "DEFAULT_FRONTEND_PLUGIN_VERSION",
            "toolchainSdkmanJava", "DEFAULT_SDKMAN_JAVA",
            "toolchainSdkmanMvnd", "DEFAULT_SDKMAN_MVND");

    private static String helper(String method) throws ReflectiveOperationException {
        return (String) Class.forName(ModelHelper.class.getName()).getMethod(method).invoke(null);
    }

    @Test
    @DisplayName("TP-70 duplicated defaults equal the JSL template defaults")
    void defaultsEqualJslTemplateDefaults() throws Exception {
        for (Map.Entry<String, String> entry : DEFAULTS.entrySet()) {
            assertEquals(ToolchainTestSupport.jslDefault(entry.getValue()), helper(entry.getKey()),
                    "ModelHelper." + entry.getKey() + " must equal the JSL template " + entry.getValue());
        }
    }

    @Test
    @DisplayName("TP-70 shared wrapper templates are byte-identical to the JSL template's")
    void sharedTemplatesAreByteIdentical() throws Exception {
        Map<String, String> shared = Map.of(
                "mvnw.hbs", "mvnw.hbs",
                "mvnw.cmd.hbs", "mvnw.cmd.hbs",
                "mvn/wrapper/maven-wrapper.properties.hbs", "mvn/wrapper/maven-wrapper.properties.hbs",
                "pnpmw.hbs", "pnpmw.hbs",
                "pnpmw.cmd.hbs", "pnpmw.cmd.hbs",
                "sdkmanrc.hbs", "sdkmanrc.hbs");
        for (Map.Entry<String, String> entry : shared.entrySet()) {
            Path ours = ToolchainTestSupport.repoRoot().resolve(TEMPLATE_DIR).resolve(entry.getKey());
            assertTrue(Files.isRegularFile(ours), "missing template " + ours);
            byte[] theirs = ToolchainTestSupport.jslRootResource(entry.getValue());
            assertNotNull(theirs, "JSL template resource not on the test classpath: " + entry.getValue());
            assertArrayEquals(theirs, Files.readAllBytes(ours), entry.getKey() + " differs from the JSL template");
        }
    }

    @Test
    @DisplayName("TP-70 reference root carries the wrappers, .gitattributes and .sdkmanrc")
    void referenceRootCarriesToolchainFiles() throws Exception {
        for (Path project : ToolchainTestSupport.referenceProjects()) {
            for (String file : TOOLCHAIN_FILES) {
                assertTrue(Files.isRegularFile(project.resolve(file)), project.getFileName() + ": missing " + file);
            }
            assertFalse(Files.exists(project.resolve(".mvn/wrapper/maven-wrapper.jar")),
                    project.getFileName() + ": the wrapper is script only (no jar)");
            for (String executable : List.of("mvnw", "pnpmw", "judo.sh")) {
                assertTrue(Files.isExecutable(project.resolve(executable)),
                        project.getFileName() + "/" + executable + " must be executable");
            }
        }
    }

    @Test
    @DisplayName("TP-70 reference root line endings: .cmd CRLF, scripts LF")
    void referenceRootLineEndings() throws Exception {
        for (Path project : ToolchainTestSupport.referenceProjects()) {
            for (String cmd : List.of("mvnw.cmd", "pnpmw.cmd")) {
                assertTrue(ToolchainTestSupport.allCrlf(ToolchainTestSupport.text(project.resolve(cmd))),
                        project.getFileName() + "/" + cmd + " must be CRLF on every line");
            }
            for (String script : List.of("mvnw", "pnpmw", "judo.sh", ".sdkmanrc", ".gitattributes",
                    ".mvn/wrapper/maven-wrapper.properties")) {
                assertFalse(ToolchainTestSupport.text(project.resolve(script)).contains("\r"),
                        project.getFileName() + "/" + script + " must not contain CR");
            }
            String attributes = ToolchainTestSupport.text(project.resolve(".gitattributes"));
            for (String rule : List.of("*.cmd text eol=crlf", "mvnw text eol=lf", "pnpmw text eol=lf",
                    "*.sh text eol=lf")) {
                assertTrue(attributes.lines().anyMatch(rule::equals), ".gitattributes lacks rule: " + rule);
            }
        }
    }

    @Test
    @DisplayName("TP-70 reference root pins the JSL template defaults")
    void referenceRootPinsTemplateDefaults() throws Exception {
        String maven = ToolchainTestSupport.jslDefault("DEFAULT_MAVEN_VERSION");
        String repo = ToolchainTestSupport.jslDefault("DEFAULT_MAVEN_REPO_URL");
        for (Path project : ToolchainTestSupport.referenceProjects()) {
            String properties = ToolchainTestSupport.text(project.resolve(".mvn/wrapper/maven-wrapper.properties"));
            assertTrue(properties.contains("distributionType=only-script"), "wrapper must be script only");
            assertTrue(properties.contains("distributionUrl=" + repo + "/org/apache/maven/apache-maven/" + maven
                    + "/apache-maven-" + maven + "-bin.zip"), "distributionUrl must be Maven " + maven);

            assertEquals(List.of("java=" + ToolchainTestSupport.jslDefault("DEFAULT_SDKMAN_JAVA"),
                            "mvnd=" + ToolchainTestSupport.jslDefault("DEFAULT_SDKMAN_MVND")),
                    ToolchainTestSupport.text(project.resolve(".sdkmanrc")).lines().toList(),
                    ".sdkmanrc pins the JDK and mvnd only, never a maven");

            String pnpmw = ToolchainTestSupport.text(project.resolve("pnpmw"));
            assertEquals(ToolchainTestSupport.jslDefault("DEFAULT_NODE_VERSION"), shellValue(pnpmw, "PNPMW_NODE_VERSION"));
            assertEquals(ToolchainTestSupport.jslDefault("DEFAULT_PNPM_VERSION"), shellValue(pnpmw, "PNPMW_PNPM_VERSION"));
            assertEquals(ToolchainTestSupport.jslDefault("DEFAULT_FRONTEND_PLUGIN_VERSION"),
                    shellValue(pnpmw, "PNPMW_FRONTEND_PLUGIN_VERSION"));
        }
    }

    @Test
    @DisplayName("TP-70 reference judo.sh selects Maven through JUDO_MVN with the mvnd default and the mvnw fallback")
    void referenceJudoShMavenSelection() throws Exception {
        for (Path project : ToolchainTestSupport.referenceProjects()) {
            String judo = ToolchainTestSupport.text(project.resolve("judo.sh"));
            assertTrue(judo.contains("MVN=\"$PROJECT_ROOT/mvnw\""), "mvnw must stay the pinned fallback and switch");
            assertTrue(judo.contains("mvnd | mvnd.cmd | mvnd.exe)"), "JUDO_MVN may name mvnd");
            assertTrue(judo.contains("mvnw | mvnw.cmd)"), "JUDO_MVN may name the project's mvnw");
            assertFalse(judo.contains("install_maven_wrapper"), "no hand-made wrapper installation");
            assertTrue(judo.contains("JUDO_SDKMAN"), "JUDO_SDKMAN=0 must skip sdkman");

            Pattern commandPosition = Pattern.compile("(^|\\$\\(|;|&&|\\|\\|)\\s*mvnd?\\s+(?![|)])");
            // The usage text is prose, not commands; everything else is scanned.
            String commands = judo.replace(functionBody(judo, "print-help"), "");
            for (String line : commands.split("\n")) {
                assertFalse(commandPosition.matcher(line).find(), "bare mvn/mvnd command in judo.sh: " + line);
            }

            // Phase one: syntax only, before the usage text, argument parsing and sdkman.
            int validate = lineOf(judo, "validate_judo_mvn");
            int usage = lineOf(judo, "[ $# -eq 0 ] && print-help && exit 0");
            int parse = lineOf(judo, "parse_command_args");
            int sdkman = lineOf(judo, "setup_sdkman");
            assertTrue(validate > 0 && validate < usage && usage < parse && parse < sdkman,
                    "JUDO_MVN validation, usage and argument parsing must precede setup_sdkman (" + validate + ","
                            + usage + "," + parse + "," + sdkman + ")");
            assertEquals(-1, lineOf(judo, "resolve_maven"), "no unconditional top-level resolve_maven call");

            // Phase two: lazy, printed once, before the first Maven invocation, after sdkman (and its selfupdate).
            String resolve = functionBody(judo, "resolve_maven");
            assertTrue(resolve.contains("[ \"${MVN_RESOLVED:-0}\" -eq 1 ] && return 0"), "resolve_maven runs once");
            assertTrue(resolve.contains("command -v mvnd"), "the default looks for mvnd");
            assertTrue(resolve.contains("mvnd is not available") && resolve.contains("JUDO_MVN=mvnw"),
                    "the fallback prints one notice naming JUDO_MVN=mvnw");
            assertTrue(resolve.contains("cannot be executed") && resolve.contains("exit 22"),
                    "an explicit but missing mvnd fails naming JUDO_MVN=mvnw");
            assertTrue(resolve.contains("MVN=\"$PROJECT_ROOT/mvnw\""), "the wrapper is the root's, path-qualified");
            assertEquals(2, resolve.split("command -v mvnd.cmd", -1).length - 1,
                    "msys/cygwin: both the default and the explicit bare JUDO_MVN=mvnd also try mvnd.cmd");
            for (String function : List.of("build", "upgrade_postgresql_schema")) {
                String body = functionBody(judo, function);
                assertTrue(body.contains("resolve_maven") && body.contains("\"$MVN\"")
                                && body.indexOf("resolve_maven") < body.indexOf("\"$MVN\""),
                        function + " must resolve Maven before its first Maven invocation");
            }
            String[] lines = judo.split("\n");
            for (String block : List.of("update", "generateRoot", "generate")) {
                int start = lineOf(judo, "if [ $" + block + " -eq 1 ]; then");
                assertTrue(start > 0, "missing " + block + " block");
                int resolveAt = -1;
                int mavenAt = -1;
                for (int i = start; i < lines.length && !lines[i].equals("fi"); i++) {
                    if (resolveAt < 0 && lines[i].trim().equals("resolve_maven")) {
                        resolveAt = i;
                    }
                    if (mavenAt < 0 && lines[i].contains("\"$MVN\"")) {
                        mavenAt = i;
                    }
                }
                assertTrue(resolveAt > 0 && resolveAt < mavenAt, block + " block must resolve Maven before invoking it");
                assertTrue(lines[resolveAt + 1].trim().equals("stop_maven_daemon"),
                        block + " block must stop the daemon right after resolving");
            }
            int update = lineOf(judo, "if [ $update -eq 1 ]; then");
            assertTrue(lines[update].trim().equals("sdkman_selfupdate") && lines[update + 1].trim().equals("resolve_maven"),
                    "update resolves Maven after the sdkman selfupdate");

            // Daemon commands run whenever mvnd is selected; helpers stay on the wrapper.
            assertTrue(functionBody(judo, "stop_maven_daemon").contains("MVN_IS_MVND -eq 1"),
                    "stop/purge whenever the selected Maven is mvnd");
            assertTrue(functionBody(judo, "project_version").contains("\"$PROJECT_ROOT/mvnw\""),
                    "version evaluation stays on the wrapper");
            assertTrue(judo.contains("JUDO_MVN=mvnw"), "usage documents the mvnw switch");
        }
    }

    @Test
    @DisplayName("TP-70 regenerate-project.sh selects Maven like judo.sh and guards sdk env")
    void regenerateScriptSelectsMaven() throws Exception {
        String script = ToolchainTestSupport.text(ToolchainTestSupport.repoRoot().resolve("regenerate-project.sh"));
        assertTrue(script.contains("mvnd | mvnd.cmd | mvnd.exe)") && script.contains("mvnw | mvnw.cmd)"),
                "JUDO_MVN may name mvnd or mvnw");
        assertTrue(script.contains("command -v mvnd"), "mvnd is the default when available");
        assertEquals(2, script.split("command -v mvnd.cmd", -1).length - 1,
                "msys/cygwin: default and explicit bare mvnd also try mvnd.cmd");
        assertTrue(script.contains("MVN=./mvnw"), "the wrapper is the fallback and the switch");
        assertTrue(script.contains("mvnd is not available"), "one fallback notice");
        assertTrue(script.contains("exit 22"), "rejected JUDO_MVN values exit 22");
        assertTrue(script.contains("JUDO_SDKMAN"), "JUDO_SDKMAN=0 skips sdkman");
        assertFalse(script.lines().anyMatch(l -> l.trim().equals("sdk env")),
                "a bare 'sdk env' aborts under set -e; it must be guarded");
        assertTrue(script.contains("sdk env ||"), "sdk env must be guarded with a clear message");
        assertFalse(Pattern.compile("(^|\\s)(mvnd?)\\s+-").matcher(script).find(), "no bare mvn/mvnd in the script");
    }

    @Test
    @DisplayName("TP-70 every goal@execution-id reference judo.sh invokes exists in the reference root pom")
    void referenceJudoShExecutionsExistInRootPom() throws Exception {
        // Invocations aimed at the generated application pom (-f ${APP_DIR}) are out of scope: that pom is generated.
        Pattern execution = Pattern.compile("[\\w.${}-]+:[\\w-]+@([\\w.-]+)");
        for (Path project : ToolchainTestSupport.referenceProjects()) {
            String pom = ToolchainTestSupport.text(project.resolve("pom.xml"));
            for (String line : ToolchainTestSupport.text(project.resolve("judo.sh")).split("\n")) {
                if (line.contains("-f ${APP_DIR}")) {
                    continue;
                }
                Matcher matcher = execution.matcher(line);
                while (matcher.find()) {
                    assertTrue(pom.contains("<id>" + matcher.group(1) + "</id>"), project.getFileName()
                            + "/judo.sh invokes execution '" + matcher.group(1) + "' that the root pom lacks: " + line.trim());
                }
            }
        }
    }

    @Test
    @DisplayName("TP-70 reference .gitignore ignores .nodejs and no toolchain file")
    void referenceGitignore() throws Exception {
        assertTrue(ToolchainTestSupport.text(ToolchainTestSupport.repoRoot().resolve(TEMPLATE_DIR + "/gitignore.hbs"))
                .lines().anyMatch(".nodejs"::equals), "gitignore.hbs must ignore .nodejs");
        for (Path project : ToolchainTestSupport.referenceProjects()) {
            assertTrue(ToolchainTestSupport.text(project.resolve(".gitignore")).lines().anyMatch(".nodejs"::equals),
                    project.getFileName() + "/.gitignore must ignore .nodejs");
            for (String file : TOOLCHAIN_FILES) {
                String relative = ToolchainTestSupport.repoRoot().relativize(project.resolve(file)).toString();
                int exit = ToolchainTestSupport.git("check-ignore", "--no-index", "-q", "--", relative).exitCode();
                assertEquals(1, exit, relative + " must not be ignored by git");
            }
        }
    }

    /** Text of the shell function (from its definition line to the closing brace at column 0). */
    private static String functionBody(String script, String name) {
        String[] lines = script.split("\n");
        for (int i = 0; i < lines.length; i++) {
            if (lines[i].startsWith(name + " () {")) {
                StringBuilder body = new StringBuilder();
                for (int j = i; j < lines.length; j++) {
                    body.append(lines[j]).append('\n');
                    if (lines[j].equals("}")) {
                        return body.toString();
                    }
                }
            }
        }
        throw new AssertionError("function not found: " + name);
    }

    /** 1-based number of the first line that is exactly the given command at column 0 (not a function definition). */
    private static int lineOf(String script, String command) {
        String[] lines = script.split("\n");
        for (int i = 0; i < lines.length; i++) {
            if (lines[i].equals(command)) {
                return i + 1;
            }
        }
        return -1;
    }

    private static String shellValue(String script, String name) throws IOException {
        Matcher matcher = Pattern.compile("^" + name + "=\"([^\"]*)\"$", Pattern.MULTILINE).matcher(script);
        assertTrue(matcher.find(), name + " not assigned in pnpmw");
        return matcher.group(1);
    }
}
