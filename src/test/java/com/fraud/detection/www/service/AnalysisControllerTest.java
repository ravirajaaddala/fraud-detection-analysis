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

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.fraud.detection.www.controller.AnalysisController;
import com.fraud.detection.www.entity.LoginHistoryEntity;
import com.fraud.detection.www.repository.LoginHistoryRepository;

/**
 * 
 */
@WebMvcTest(AnalysisController.class)
@AutoConfigureMockMvc
@Import(LoginHistoryService.class)
public class AnalysisControllerTest {
	
	@Autowired
	private MockMvc mockmvc;
	
	@MockitoBean 
	private LoginHistoryRepository loginHistoryRepository;

	@Test
	public void testgetFlaggedEvents() throws Exception {
		List<LoginHistoryEntity> loginHistoryEntities = new ArrayList<LoginHistoryEntity>();
		LoginHistoryEntity loginHistoryEntity = new LoginHistoryEntity();
		loginHistoryEntity.setDevice("Iphone");
		loginHistoryEntity.setFlagged(false);
		loginHistoryEntity.setIpaddress("w323");
		loginHistoryEntity.setLocation("jax");
		loginHistoryEntity.setRiskLevel("Low");
		loginHistoryEntity.setScore(20);
		loginHistoryEntity.setTimestamp(Instant.now());
		loginHistoryEntity.setUserId("ravi");
		loginHistoryEntities.add(loginHistoryEntity);
		when(loginHistoryRepository.findAllHistoryOfFlaggedUsers()).thenReturn(loginHistoryEntities);
		mockmvc.perform(get("/fraud-analysis/flagged")).andExpect(status().isOk());
	}
	
}
