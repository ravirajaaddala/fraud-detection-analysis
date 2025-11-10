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
package com.fraud.detection.www.controller;

import java.util.HashMap;
import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fraud.detection.www.dto.LoginEvent;
import com.fraud.detection.www.dto.LoginHistory;
import com.fraud.detection.www.service.LoginEventService;
import com.fraud.detection.www.service.LoginHistoryService;

/**
 * 
 */
@SuppressWarnings({ "rawtypes", "unchecked" })
@RestController
@RequestMapping("/fraud-analysis")
public class AnalysisController {

	
	private LoginEventService loginEventService;
	private LoginHistoryService analysisService;

	public AnalysisController(LoginHistoryService analysisService, LoginEventService loginEventService) {
		this.analysisService = analysisService;
		this.loginEventService = loginEventService;
	}

	@GetMapping("/flagged")
	public ResponseEntity<List<LoginHistory>> getFlaggedEvents() {
		List<LoginHistory> loginHistory = analysisService.getFlaggedHistory();
		return new ResponseEntity(loginHistory, getJsonHeader(), HttpStatus.OK);
	}

	@PutMapping("/flag-notes")
	public ResponseEntity<HashMap<String, String>> flagNotes(@RequestParam("userId") String userId,
			@RequestParam("notes") String notes) {
		HashMap<String, String> response = new HashMap<String, String>();
		try {
			analysisService.updateNotes(userId, notes);
			response.put("NOTES_STATUS", "Notes added successfully");
		} catch (Exception e) {
			e.printStackTrace();
			response.put("NOTES_STATUS", "Failed to add notes");
		}
		return new ResponseEntity(response, getJsonHeader(), HttpStatus.OK);
	}
	
	@PutMapping("/log-event")
	public ResponseEntity<HashMap<String, String>> logevent(@RequestBody LoginEvent loginEvent) {
		HashMap<String, String> response = new HashMap<String, String>();
		try {
			loginEventService.analyze(loginEvent);
			response.put("LOG_STATUS", "Notes added successfully");
		} catch (Exception e) {
			e.printStackTrace();
			response.put("LOG_STATUS", "Failed to add notes");
		}
		return new ResponseEntity(response, getJsonHeader(), HttpStatus.OK);
	}

	public HttpHeaders getJsonHeader() {
		HttpHeaders resHeader = new HttpHeaders();
		resHeader.setContentType(MediaType.APPLICATION_JSON);
		return resHeader;
	}

}
