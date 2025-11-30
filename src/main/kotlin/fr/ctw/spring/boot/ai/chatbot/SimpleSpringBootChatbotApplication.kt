package fr.ctw.spring.boot.ai.chatbot

import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.chat.model.ChatResponse
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController
import reactor.core.publisher.Flux

@SpringBootApplication
class SimpleSpringBootChatbotApplication


@RestController
class ChatController(private val chatClient: ChatClient) {

    @Autowired
    constructor(chatClientBuilder: ChatClient.Builder) : this(chatClient = chatClientBuilder.build())

    @GetMapping("/chat")
    fun chat(): String? =
        chatClient
            .prompt("Tell me interesting facts about Java")
            .call()
            .content()

    @GetMapping("/stream")
    fun stream(): Flux<String> =
        chatClient
            .prompt("Tell me interesting facts about Java")
            .stream()
            .content()
}

fun main(args: Array<String>) {
	runApplication<SimpleSpringBootChatbotApplication>(*args)
}
