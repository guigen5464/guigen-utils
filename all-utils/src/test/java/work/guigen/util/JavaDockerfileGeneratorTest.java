package work.guigen.util;

import org.junit.jupiter.api.Test;

public class JavaDockerfileGeneratorTest {
    @Test
    public void testGenerateJavaDockerfile() {
        String projectName = "km-server";
        JavaDockerfileGenerator generator = new JavaDockerfileGenerator();
        generator.setProjectName(projectName);
        System.out.println(generator.generateTextByTemplate());
    }

}
