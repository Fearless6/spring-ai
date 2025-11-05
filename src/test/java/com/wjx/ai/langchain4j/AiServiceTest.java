package com.wjx.ai.langchain4j;

import com.wjx.ai.langchain4j.assistant.Assistant;
import com.wjx.ai.langchain4j.assistant.MemoryChatAssistant;
import com.wjx.ai.langchain4j.assistant.SeparateChatAssistant;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.spring.AiService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AiServiceTest {


    @Autowired
    private Assistant assistant;

    @Autowired
    private OllamaChatModel ollamaChatModel;

    @Autowired
    private OpenAiChatModel openAiChatModel;
    @Test
    public void testAssistant() {
        String answer = assistant.chat("你是谁");
        System.out.println(answer);
    }

    @Test
    public void testAssistant2() {
        MessageWindowChatMemory messageWindowChatMemory = MessageWindowChatMemory.withMaxMessages(10);
        Assistant assistant = AiServices.builder(Assistant.class)
                .chatLanguageModel(openAiChatModel)
                .chatMemory(messageWindowChatMemory)
                .build();
        String answer = assistant.chat("我是京星");
        System.out.println(answer);

        String answer2 = assistant.chat("我是谁");
        System.out.println(answer2);

    }

    @Autowired
    private MemoryChatAssistant memoryChatAssistant;

    @Test
    public void testAssistant3() {

        String answer = memoryChatAssistant.chat("我是京星");
        System.out.println(answer);

        String answer2 = memoryChatAssistant.chat("我是谁");
        System.out.println(answer2);

    }

    @Autowired
    private SeparateChatAssistant separateChatAssistant;

    @Test
    public void testAssistant4() {

        String answer = separateChatAssistant.chat(1,"我的名字是京星");
        System.out.println(answer);

        String answer2 = separateChatAssistant.chat(1, "我是谁");
        System.out.println(answer2);

    }
}
