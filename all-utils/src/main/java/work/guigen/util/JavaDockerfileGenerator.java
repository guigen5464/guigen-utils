package work.guigen.util;

import lombok.Getter;
import lombok.Setter;
import org.apache.commons.lang3.StringUtils;
import work.guigen.entity.ReplaceOption;

import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
public class JavaDockerfileGenerator extends TextGenerator {
    private String jdkVersion;
    private String projectName;

    private String template;
    private List<ReplaceOption> replaceOptionList;

    public static String DEFAULT_JDK_VERSION = "20";
    public static String DOCKERFILE_TEMPLATE = """
            FROM openjdk:{jdkVersion}
            WORKDIR /opt
            COPY target/{projectName}-1.0-SNAPSHOT.jar /opt
            EXPOSE 8080
            # RUN
            CMD ["java", "-jar", "/opt/{projectName}-1.0-SNAPSHOT.jar"]

                        """;

    @Override
    public void preGenerateTextByTemplate() {
        if (template == null) {
            template = DOCKERFILE_TEMPLATE;
        }
        if (replaceOptionList == null) {
            replaceOptionList = new ArrayList<>();
            // 决定使用的jdk版本
            String currentJdkVersion;
            if (StringUtils.isBlank(jdkVersion)) {
                currentJdkVersion = DEFAULT_JDK_VERSION;
            } else {
                currentJdkVersion = jdkVersion;
            }
            replaceOptionList.add(ReplaceOption.builder().regex("\\{jdkVersion}").replacement(currentJdkVersion).build());
            replaceOptionList.add(ReplaceOption.builder().regex("\\{projectName}").replacement(projectName).build());
        }
    }

    public JavaDockerfileGenerator() {
    }

    public JavaDockerfileGenerator(String jdkVersion, String projectName) {
        this.jdkVersion = jdkVersion;
        this.projectName = projectName;
    }

}
