package com.actmq.singlepackage;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class P2pListener {

	@JmsListener(destination = "p2pqueue")
	public void reciveMessagep2p(String message) {
		System.out.println("✅ Received Consumer p2p queue message: " + message);
	}
}
