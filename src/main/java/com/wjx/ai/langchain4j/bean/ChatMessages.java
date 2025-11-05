package com.wjx.ai.langchain4j.bean;

import lombok.Data;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document("chat_messages")
public class ChatMessages {

    // 映射MongoDb文档的_id字段
    @Id
    private ObjectId messageId;

    private String memoryId;

    private String content;

}
