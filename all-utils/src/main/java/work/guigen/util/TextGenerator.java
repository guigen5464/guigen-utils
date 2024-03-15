package work.guigen.util;

import work.guigen.entity.ReplaceOption;

import java.util.List;

public abstract class TextGenerator {
    /**
     * @return 替换模板
     */
    public abstract String getTemplate();

    /**
     * @return 替换的内容、细节
     */
    public abstract List<ReplaceOption> getReplaceOptionList();

    /**
     * 生成替换后的文本
     */
    public String generateTextByTemplate() {
        // 自定义替换文本前的行动
        preGenerateTextByTemplate();
        String template = getTemplate();
        List<ReplaceOption> replaceOptionList = getReplaceOptionList();
        // 非空判断
        if (template == null || replaceOptionList == null) {
            return template;
        }
        // 替换内容
        String text = template;
        for (ReplaceOption replaceOption : replaceOptionList) {
            text = text.replaceAll(replaceOption.getRegex(), replaceOption.getReplacement());
        }
        return text;
    }

    public void preGenerateTextByTemplate() {

    }

}
