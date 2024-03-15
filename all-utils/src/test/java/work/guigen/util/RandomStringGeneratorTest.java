package work.guigen.util;

import org.junit.jupiter.api.Test;

/**
 * @author guigen
 * @since 1.0
 */
public class RandomStringGeneratorTest {
    @Test
    public void testGenerateString() {
        System.out.println(RandomStringGenerator.generateString(10));
    }

}
