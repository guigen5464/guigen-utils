package work.guigen.prospect.jackson;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

/**
 * <a href="https://github.com/FasterXML/jackson-databind">...</a>
 */
public class JsonMapperTest {

    /**
     * 原文说JsonMapper可以复用
     */
    @Test
    public void test() throws JsonProcessingException {
        // create once, reuse
        ObjectMapper mapper = new ObjectMapper();
        MyValue value = mapper.readValue("{\"name\":\"Bob\", \"age\":13}", MyValue.class);
        System.out.println(value);
    }

    static class MyValue {
        public String name;
        public int age;
    }

}
