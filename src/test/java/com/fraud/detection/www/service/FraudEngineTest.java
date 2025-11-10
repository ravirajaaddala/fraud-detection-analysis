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

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.fraud.detection.www.dto.LoginEvent;
import com.fraud.detection.www.dto.LoginHistory;

class FraudEngineTest {

    private FraudRuleEngine fraudEngine;
    private LoginHistory history ;

    @BeforeEach
    void setup() {
        fraudEngine = new FraudRuleEngine(); 
        history = new LoginHistory();
        Set<String> devices = new HashSet<String>();
        devices.add("Iphone");
        Set<String> locations = new HashSet<String>();
        locations.add("jacksonville");
		history.setLocations(locations);
		history.setLastKnownLocation("jacksonville");
		history.setDevices(devices);
		Set<Instant> ts = new HashSet<Instant>();
		ts.add(Instant.now());
		history.setLoginTimestamps(ts);
    }

    @Test
    void testLowRiskTransaction() {
    	LoginEvent event = new LoginEvent();
    	event.setDeviceId("Iphone");
    	event.setFaceMatch(true);
    	event.setIpAddress("1.2.3.4");
    	event.setLoginType("password");
    	event.setLocation("jacksonville");
        int score = fraudEngine.evaluate(event, history);
        System.out.println("score = "+score);
        assertTrue(score < 30, "Expected low risk for small transaction");
    }

    @Test
    void testHighRiskTransaction() {
    	LoginEvent event = new LoginEvent();
    	event.setDeviceId("MAC");
    	event.setFaceMatch(false);
    	event.setIpAddress("1.2.3.4");
    	event.setLoginType("password");
    	event.setLocation("kansas");
        int score = fraudEngine.evaluate(event, history);
        System.out.println("score = "+score);
        assertTrue(score > 80, "Expected high risk for suspicious transfer");
    }

    @Test
    void testNullEventThrowsException() {
        assertThrows(NullPointerException.class, () -> fraudEngine.evaluate(null,null));
    }
}
