package com.wjx.ai.langchain4j.assistant;


import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;

@AiService(wiringMode = AiServiceWiringMode.EXPLICIT,
        chatModel = "openAiChatModel",
        chatMemory = "chatMemory"
)
public interface MemoryChatAssistant {


    @UserMessage("你是我的好朋友，请用上海话回答问题，并且可以添加一些表情符号，{{message}}")
    String chat(@V("message") String message);

}
