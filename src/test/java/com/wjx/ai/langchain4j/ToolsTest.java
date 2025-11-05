package com.wjx.ai.langchain4j;


import com.wjx.ai.langchain4j.assistant.SeparateChatAssistant;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ToolsTest {

    @Autowired
    private SeparateChatAssistant separateChatAssistant;

    @Test
    public void test() {
        String chat = separateChatAssistant.chat(99, "1 + 2等于几呢，475695037565的平方根是多少呢");
        System.out.println(chat);
    }
}
