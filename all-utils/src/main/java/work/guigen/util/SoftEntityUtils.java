package work.guigen.util;

import java.util.List;
import java.util.Objects;
import java.util.function.Function;

public class SoftEntityUtils {

    /**
     * 根据指定的方法判断两个对象是否相同
     */
    public <T> boolean checkEntityEquals(T t1, T t2, List<Function<T, Object>> checkMethods) {
        if (t1 == null && t2 == null) {
            return true;
        }
        if (t1 != null && t2 != null) {
            for (Function<T, Object> checkMethod : checkMethods) {
                Object v1 = checkMethod.apply(t1);
                Object v2 = checkMethod.apply(t2);
                if (!Objects.equals(v1, v2)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

}
