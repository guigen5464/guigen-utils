package work.guigen.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 * 字符串生成工具
 *
 * @author guigen
 * @since 1.0
 */
public class RandomStringGenerator {
    public static int minLength = 0;
    public static int maxLength = 10000;

    private final static Character[] numbers = new Character[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
    private final static Character[] lowerLetters = new Character[]{'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n',
            'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
    private final static Character[] upperLetters = new Character[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N',
            'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

    /**
     * 生成随机字符串。
     */
    public static String generateString(int length) {
        if (length < minLength) {
            throw new IllegalArgumentException("Wrong Input Length: " + length);
        }
        if (length > maxLength) {
            throw new IllegalArgumentException("Length is too big: " + length);
        }
        Character[] eligibleCharacters = getEligibleCharacters();
        int characterSize = eligibleCharacters.length;
        // 拼接字符串
        StringBuilder stringBuilder = new StringBuilder();
        // 这里性能可以优化
        for (int i = 0; i < length; i++) {
            stringBuilder.append(eligibleCharacters[new Random().nextInt(characterSize)]);
        }
        return stringBuilder.toString();
    }

    /**
     * 根据条件选出所有符合的字符。
     */
    public static Character[] getEligibleCharacters() {
        List<Character> eligibleChars = new ArrayList<>();
        eligibleChars.addAll(Arrays.asList(numbers));
        eligibleChars.addAll(Arrays.asList(lowerLetters));
        eligibleChars.addAll(Arrays.asList(upperLetters));
        return eligibleChars.toArray(new Character[0]);
    }

}
