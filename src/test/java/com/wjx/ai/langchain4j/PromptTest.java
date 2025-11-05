package com.wjx.ai.langchain4j;


import com.alibaba.fastjson.JSON;
import com.wjx.ai.langchain4j.assistant.MemoryChatAssistant;
import com.wjx.ai.langchain4j.assistant.SeparateChatAssistant;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class PromptTest {

    @Autowired
    private SeparateChatAssistant separateChatAssistant;

    @Autowired
    private MemoryChatAssistant memoryChatAssistant;

    @Autowired
    private ChatMemoryProvider chatMemoryProvider;

    @Test
    public void test4() {
        System.out.println(JSON.toJSONString(chatMemoryProvider));
    }

    @Test
    public void test() {
        String answer = separateChatAssistant.chat(3, "你知道我是谁吗");
        System.out.println(answer);
    }

    @Test
    public void test2() {
        String answer = separateChatAssistant.chat(4, "今天是几号啊");
        System.out.println(answer);
    }

    @Test
    public void test3() {
        String answer = memoryChatAssistant.chat("我是王京星");
        System.out.println(answer);

        String answer1 = memoryChatAssistant.chat("我今年25岁");
        System.out.println(answer1);

        String answer3 = memoryChatAssistant.chat("你知道我是谁吗");
        System.out.println(answer3);

    }
}
