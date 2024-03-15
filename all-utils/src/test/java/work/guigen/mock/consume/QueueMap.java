package work.guigen.mock.consume;

import lombok.Getter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class QueueMap {
    /**
     * key：队列命
     * value：队列消息
     */
    @Getter
    private static final Map<String, List<Message>> queueMap = new HashMap<>();

}
