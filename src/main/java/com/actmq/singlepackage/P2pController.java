package com.actmq.singlepackage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.jms.Queue;

@RestController
@RequestMapping("/activemq/p2p")
public class P2pController {

	
	@Autowired
	private JmsTemplate jmsTemplate;
	@Autowired
	private Queue queue;
	
	
	@PostMapping("/sendMessage")
	public String sendMessageP2p(@RequestParam String message) {
		jmsTemplate.convertAndSend(queue, message);
		System.out.println(message);
		return "P2p message send successfully"+message;
	}
}
