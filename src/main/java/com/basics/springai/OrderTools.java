package com.basics.springai;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class OrderTools {

	private final Map<String, String> orders = Map.of(
			"0-1001",
			"headphones, $129.00, SHIPPED, not delivered",
			"0-1002",
			"running shoes, $89.50, Delivered 10 days ago");


	@Tool(description = "Look up an order by its ID, for example 0-1001 returns product, price and status.")
	public String lookUpOrder(@ToolParam(description = "the order id for example 0-1001") String orderId) {
		return orders.getOrDefault(orderId.trim()
				.toUpperCase(), "no order with orderID found" + orderId);
	}
}
