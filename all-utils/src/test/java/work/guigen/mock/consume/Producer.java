package work.guigen.mock.consume;//package work.guigen.mock.consume;
//
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.ArrayList;
//
//@RestController
//public class Producer {
//
//    @PostMapping("/produce")
//    public void produce(@RequestBody Message message) {
//        QueueMap.getQueueMap().computeIfAbsent(message.getQueue(),
//                        queue -> new ArrayList<>())
//                .add(message);
//    }
//
//}
