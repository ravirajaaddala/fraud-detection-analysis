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

import static org.hamcrest.CoreMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.fraud.detection.www.dto.LoginEvent;
import com.fraud.detection.www.util.FraudScore;

/**
 * 
 */
@ExtendWith(MockitoExtension.class)
public class LoginEventServiceTest {

	@Mock
	LoginHistoryService loginHistoryService;

	@InjectMocks
	LoginEventService loginEventService;

	@Test
	public void test() {
		String userId = "x";
		when(loginHistoryService.getHistory(userId)).thenReturn(null);

		LoginEvent loginEvent = new LoginEvent();
		loginEvent.setUserId(userId);
		doNothing().when(loginHistoryService).saveCurrentLoginIntoHistory(loginEvent, null);
		loginEventService.analyze(loginEvent);
	}
}
