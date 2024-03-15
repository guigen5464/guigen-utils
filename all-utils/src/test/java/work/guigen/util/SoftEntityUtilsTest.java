package work.guigen.util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import work.guigen.entity.CheckEntityEqualsEntity1;

import java.util.List;

public class SoftEntityUtilsTest {
    @Test
    public void testCheckEntityEquals() {
        boolean b1 = new SoftEntityUtils().checkEntityEquals(
                CheckEntityEqualsEntity1.builder().id(1L).name("abc").content("jjj").build(),
                CheckEntityEqualsEntity1.builder().id(2L).name("bcd").content("fff").build(),
                List.of(
                        CheckEntityEqualsEntity1::getId,
                        CheckEntityEqualsEntity1::getName
                )
        );
        boolean b2 = new SoftEntityUtils().checkEntityEquals(
                CheckEntityEqualsEntity1.builder().id(1L).name("abc").content("jjj").build(),
                CheckEntityEqualsEntity1.builder().id(1L).name("abc").content("fff").build(),
                List.of(
                        CheckEntityEqualsEntity1::getId,
                        CheckEntityEqualsEntity1::getName
                )
        );
        Assertions.assertFalse(b1);
        Assertions.assertTrue(b2);
    }

}
