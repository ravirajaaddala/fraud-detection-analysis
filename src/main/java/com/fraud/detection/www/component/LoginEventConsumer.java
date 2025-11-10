/**
 * Copyright (C) Ravi Raja Addala
 *
 * Licensed under the Friesian License java (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at 
 *
 *      http://www.ravirajaaddala.co.in/licenses/LICENSE-JAVA
 *
 * Unless required by applicable law or agreed to in writing, software 
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and 
 * limitations under the License.
 */
package com.fraud.detection.www.component;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.common.header.Headers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;

import com.fraud.detection.www.dto.LoginEvent;
import com.fraud.detection.www.service.LoginEventService;

@Service
public class LoginEventConsumer {

	@Autowired
	private LoginEventService loginEventService;

	//@KafkaListener(topics = "user-login-events", groupId = "login-consumer-group")
	public void consume(ConsumerRecord<String, LoginEvent> record, Acknowledgment ack) {
		String key = record.key();
		LoginEvent event = record.value();
		Headers headers = record.headers();

		// Extract headers if needed
		String source = headers.lastHeader("source") != null ? new String(headers.lastHeader("source").value())
				: "unknown";

		System.out.printf("Consumed login event for key=%s from source=%s: %s%n", key, source, event);

		loginEventService.analyze(event);

		ack.acknowledge(); // Manual offset commit
	}
}
