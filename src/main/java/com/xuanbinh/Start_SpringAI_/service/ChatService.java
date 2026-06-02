package com.xuanbinh.Start_SpringAI_.service;


import com.xuanbinh.Start_SpringAI_.dto.BillItem;
import com.xuanbinh.Start_SpringAI_.dto.ChatRequest;
import com.xuanbinh.Start_SpringAI_.dto.ExpenseInfor;
import com.xuanbinh.Start_SpringAI_.dto.FilmInfor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.memory.repository.jdbc.JdbcChatMemoryRepository;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.content.Media;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.stereotype.Service;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.multipart.MultipartFile;

import java.lang.reflect.Type;
import java.util.List;

@Service
public class ChatService {


    private final ChatClient chatClient;

    private final JdbcChatMemoryRepository jdbcChatMemoryRepository;

    public ChatService(ChatClient.Builder builder, JdbcChatMemoryRepository jdbcChatMemoryRepository) {
        this.jdbcChatMemoryRepository = jdbcChatMemoryRepository;

        ChatMemory chatMemory = MessageWindowChatMemory.builder()
                .chatMemoryRepository(jdbcChatMemoryRepository)
                .maxMessages(20)
                .build();

        chatClient  = builder
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .build();
    }


    public List<FilmInfor> chat (ChatRequest chatRequest){

        SystemMessage systemMessage = new SystemMessage(
                "" +
                        "You are Mai Xuân Bình AI" +
                        "You should response with a funny voice"+
                        "");

        UserMessage userMessage = new UserMessage(chatRequest.message());
        Prompt prompt = new Prompt(systemMessage,userMessage);

        return chatClient
                .prompt(prompt)
                .call().entity(new ParameterizedTypeReference<List<FilmInfor>>() {
                    @Override
                    public Type getType() {
                        return super.getType();
                    }
                });

    }

    public ExpenseInfor chatWithExpense (ChatRequest chatRequest){

        String conversation =  "conversaton1";

        SystemMessage systemMessage = new SystemMessage(
                "" +
                        "You are Mai Xuân Bình AI" +
                        "You should response with a funny voice"+
                        "");

        UserMessage userMessage = new UserMessage(chatRequest.message());
        Prompt prompt = new Prompt(systemMessage,userMessage);

        return chatClient
                .prompt(prompt)
                .advisors(advisorSpec -> advisorSpec.param(
                        ChatMemory.CONVERSATION_ID,conversation
                ))
                .call()
                .entity(ExpenseInfor.class);

    }


    public String chatWithImage(MultipartFile file, String message) {

        ByteArrayResource resource;

        ChatOptions chatOptions = ChatOptions.builder()
                .temperature(1D)
                .build();

        try {
            resource = new ByteArrayResource(file.getBytes());
        } catch (Exception e) {
            throw new RuntimeException(e);
    }

        Media media = Media.builder()
                .mimeType(MimeTypeUtils.parseMimeType(file.getContentType()))
                .data(resource)
                .build();

        return chatClient.prompt()
                .options(chatOptions)
                .system("You are Mai Xuân Bình AI")
                .user(user -> user
                        .media(media)
                        .text(message))
                .call()
                .content();
    }

    public List<BillItem> chatWithImageBillItem(MultipartFile file, String message) {

        ByteArrayResource resource;

        ChatOptions chatOptions = ChatOptions.builder()
                .temperature(1D)
                .build();

        try {
            resource = new ByteArrayResource(file.getBytes());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        Media media = Media.builder()
                .mimeType(MimeTypeUtils.parseMimeType(file.getContentType()))
                .data(resource)
                .build();

        return chatClient.prompt()
                .options(chatOptions)
                .system("You are Mai Xuân Bình AI")
                .user(user -> user
                        .media(media)
                        .text(message))
                .call()
                .entity(new ParameterizedTypeReference<List<BillItem>>() {
                    @Override
                    public Type getType() {
                        return super.getType();
                    }
                });
    }


}
