package com.xuanbinh.Start_SpringAI_.controller;

import com.xuanbinh.Start_SpringAI_.dto.BillItem;
import com.xuanbinh.Start_SpringAI_.dto.ChatRequest;
import com.xuanbinh.Start_SpringAI_.dto.ExpenseInfor;
import com.xuanbinh.Start_SpringAI_.dto.FilmInfor;
import com.xuanbinh.Start_SpringAI_.service.ChatService;
import org.springframework.ai.chat.memory.repository.jdbc.JdbcChatMemoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.BodyInserters;

import java.util.List;

@RestController()

public class ChatController {

    private final ChatService chatService;



    public ChatController(ChatService chatService, JdbcChatMemoryRepository jdbcChatMemoryRepository) {
        this.chatService = chatService;
    }

    @PostMapping("/chat")
    public List<FilmInfor> chat(@RequestBody ChatRequest chatRequest){
        return chatService.chat(chatRequest);
    }

    @PostMapping("/chatwithExpense")
    public ExpenseInfor chatwithExpense(@RequestBody ChatRequest chatRequest){
        return chatService.chatWithExpense(chatRequest);
    }

    @PostMapping("/chat_with_img")
    public String chatWithImage(@RequestParam("file")MultipartFile file,
                                @RequestParam("message") String message){
        return chatService.chatWithImage(file,message);
    }

    @PostMapping("/chat_with_img_billitem")
    public List<BillItem> chatWithImageBillItem(@RequestParam("file")MultipartFile file,
                                                @RequestParam("message") String message){
        return chatService.chatWithImageBillItem(file,message);
    }
}
