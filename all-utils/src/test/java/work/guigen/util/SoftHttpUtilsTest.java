package work.guigen.util;

import work.guigen.mock.consume.Message;

public class SoftHttpUtilsTest {

    public static final String DEFAULT_HOST = "http://localhost:8080";
    public static final String DEFAULT_PRODUCE_URL = DEFAULT_HOST + "/produce";
    public static final String DEFAULT_CONSUME_URL = DEFAULT_HOST + "/consume";
    public static final String DEFAULT_GET_URL = DEFAULT_HOST + "/get";

//    @Test
    public void testProduce() {
        SoftHttpUtils.post(DEFAULT_PRODUCE_URL,
                Message.builder()
                        .message("生产一条消息")
                        .queue("test.abc")
                        .build());
    }

//    @Test
//    public void testErrorGet() {
//        Message message = SoftHttpUtils.getOne(DEFAULT_GET_URL,
//                Message.class);
//        System.out.println(message);
//    }

//    @Test
    public void testGet() {
//        Message message = SoftHttpUtils.getParameterized(
//                DEFAULT_GET_URL + "?queue=test.abc", Message.class);
        Message message = SoftHttpUtils.getOne(
                DEFAULT_GET_URL + "?queue=test.abc", Message.class);
        System.out.println(message);
    }

}
