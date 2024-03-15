package work.guigen.util;

import com.fasterxml.jackson.databind.json.JsonMapper;

public class SoftJsonUtils {

    /**
     * holder代替双重校验
     */
    private static final class JsonMapperHolder {
        public static final JsonMapper jsonMapper = new JsonMapper();
    }

    /**
     * 可复用
     */
    public static JsonMapper getJsonMapper() {
        return JsonMapperHolder.jsonMapper;
    }

}
