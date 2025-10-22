package com.actmq.singlepackage;

import org.apache.activemq.command.ActiveMQQueue;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import jakarta.jms.Queue;

@Configuration
public class P2pConfiguration {

	@Value("${app.queue.name}")
	private String p2pName;
	@Bean
	public Queue myp2pQueue() {
		return new ActiveMQQueue(p2pName);
	}
}
