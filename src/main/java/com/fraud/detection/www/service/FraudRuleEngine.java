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
package com.fraud.detection.www.service;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

import org.springframework.stereotype.Service;

import com.fraud.detection.www.dto.LoginEvent;
import com.fraud.detection.www.dto.LoginHistory;

/**
 * 
 */
@Service
public class FraudRuleEngine {

	public int evaluate(LoginEvent event, LoginHistory history) {
		int score = 0;

		if (!event.isFaceMatch() && "password".equals(event.getLoginType())) {
			score += 40; // R2
		}

		if (isNewDevice(event, history) && isNewLocation(event, history)) {
			score += 30; // R1
		}

		if (isBlacklistedIP(event.getIpAddress())) {
			score += 50; // R3
		}

		if (isFrequentLoginAttempts(event.getUserId(), history)) {
			score += 20; // R4
		}

		if (isLocationMismatch(event, history)) {
			score += 30; // R5
		}

		return score;
	}

	private boolean isNewDevice(LoginEvent event, LoginHistory history) {
		return !history.getDevices().contains(event.getDeviceId());
	}

	private boolean isNewLocation(LoginEvent event, LoginHistory history) {
		return !history.getLocations().contains(event.getLocation());
	}

	private boolean isBlacklistedIP(String ip) {
		return List.of("192.168.1.10", "10.0.0.5").contains(ip); // mock list
	}

	private boolean isFrequentLoginAttempts(String userId, LoginHistory history) {
		Instant now = Instant.now();
		return history.getLoginTimestamps().stream().filter(ts -> Duration.between(ts, now).toSeconds() <= 60)
				.count() >= 3;
	}

	private boolean isLocationMismatch(LoginEvent event, LoginHistory history) {
		return !event.getLocation().equals(history.getLastKnownLocation());
	}
}
