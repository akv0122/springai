package com.basics.springai;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BasicsController {

	private final ChatClient chatClient;
	private final OrderTools orderTools;

	public BasicsController(ChatClient.Builder chatClientBuilder, OrderTools orderTools) {
		this.chatClient = chatClientBuilder.build();
		this.orderTools = orderTools;
	}

	@GetMapping("/api/chat")
	public String chat(@RequestParam String message) {
		return chatClient.prompt()
				.user(message)
				.call()
				.content();
	}

	@GetMapping("/api/orders")
	public String orders(@RequestParam String message) {
		return chatClient.prompt()
				.system("you help customer with their orders. User lookUpOrder tool and Never guess.")
				.user(message)
				.tools(orderTools)
				.call()
				.content();
	}


	@GetMapping("/api/read")
	public CustomerRequest read(@RequestParam String message) {
		return chatClient.prompt()
				.system("Find the order id and topic for the message")
				.user(message)
				//.tools(orderTools)
				.call()
				.entity(CustomerRequest.class);
	}

	public enum Topic{
		ORDER,
		RETURN,
		PRODUCT,
		OTHER

	}

	public record CustomerRequest(String orderId, Topic topic){}

}
