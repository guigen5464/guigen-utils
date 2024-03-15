package work.guigen.mock.consume;//package work.guigen.mock.consume;
//
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//
//@RestController
//public class Consumer {
//
//    @GetMapping("/get")
//    public Object get(String queue) {
//        List<Message> messageList = QueueMap.getQueueMap().get(queue);
//        if (messageList == null || messageList.isEmpty()) {
//            return null;
//        }
//        return messageList.get(0);
//    }
//
//    @GetMapping("/consume")
//    public Object consume(String queue) {
//        List<Message> messageList = QueueMap.getQueueMap().get(queue);
//        if (messageList == null || messageList.isEmpty()) {
//            return null;
//        }
//        return messageList.remove(0);
//    }
//
//}
