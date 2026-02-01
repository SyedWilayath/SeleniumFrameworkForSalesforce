package debug;

import io.cucumber.core.cli.Main;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RunCucumberCLI {

    @Test
    public void runLoginFeatureCLI() {
        // Force a single-scenario run by setting cucumber.features system property
        // (overrides cucumber.properties)
        System.setProperty("cucumber.features", "src/test/resources/features/auth/login.feature:4");
        String[] argv = new String[] { "-g", "steps", "src/test/resources/features/auth/login.feature:4", "--plugin",
                "pretty" };
        byte exitStatus = Main.run(argv, Thread.currentThread().getContextClassLoader());
        Assertions.assertEquals(0, exitStatus, "Cucumber CLI should return 0 on success");
    }
}
