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

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fraud.detection.www.dto.LoginEvent;
import com.fraud.detection.www.dto.LoginHistory;
import com.fraud.detection.www.entity.LoginHistoryEntity;
import com.fraud.detection.www.repository.LoginHistoryRepository;
import com.fraud.detection.www.util.FraudScore;

/**
 * 
 */
@Service
public class LoginHistoryService {

	@Autowired
	private LoginHistoryRepository loginHistoryRepository;

	public LoginHistory getHistory(String userId) {
		List<LoginHistoryEntity> loginHistoryEntities = loginHistoryRepository.findByUserId(userId);
		return getLoginHistory(loginHistoryEntities);
	}

	public List<LoginHistory> getFlaggedHistory() {
		List<LoginHistoryEntity> loginHistoryEntities = loginHistoryRepository.findAllHistoryOfFlaggedUsers();
		System.out.println("loginHistoryEntities size = " + loginHistoryEntities.size());
		Map<String, List<LoginHistoryEntity>> x = loginHistoryEntities.stream()
				.collect(Collectors.groupingBy(LoginHistoryEntity::getUserId));
		return getLoginHistories(x);
	}

	public void updateNotes(String userId, String notes) {
		LoginHistoryEntity loginHistoryEntity = loginHistoryRepository.getLatestByUserId(userId);
		loginHistoryEntity.setNotes(notes);
		loginHistoryRepository.save(loginHistoryEntity);
	}

	/**
	 * @param loginHistoryEntities
	 * @return
	 */
	private List<LoginHistory> getLoginHistories(Map<String, List<LoginHistoryEntity>> loginHistoryEntities) {
		List<LoginHistory> loginHistories = new ArrayList<>();
		for (String userId : loginHistoryEntities.keySet()) {
			loginHistories.add(getLoginHistory(loginHistoryEntities.get(userId)));
		}
		return loginHistories;
	}

	/**
	 * @param loginHistoryEntity
	 * @return
	 */
	private LoginHistory getLoginHistory(List<LoginHistoryEntity> loginHistoryEntities) {
		if (loginHistoryEntities == null || loginHistoryEntities.isEmpty()) {
			return null;
		}
		String userId = loginHistoryEntities.get(0).getUserId();
		int recentAttempts = loginHistoryEntities.size();
		String lastDevice = loginHistoryEntities.get(recentAttempts - 1).getDevice();
		String lastLocation = loginHistoryEntities.get(recentAttempts - 1).getLocation();
		boolean isFlagged = loginHistoryEntities.get(recentAttempts - 1).isFlagged();
		String notes = loginHistoryEntities.get(recentAttempts - 1).getNotes();

		Set<String> devices = loginHistoryEntities.stream().map(LoginHistoryEntity::getDevice)
				.collect(Collectors.toSet());

		Set<String> locations = loginHistoryEntities.stream().map(LoginHistoryEntity::getLocation)
				.collect(Collectors.toSet());

		Set<Instant> timeStamps = loginHistoryEntities.stream().map(LoginHistoryEntity::getTimestamp)
				.collect(Collectors.toSet());

		return new LoginHistory(userId, devices, locations, timeStamps, lastLocation, lastDevice, recentAttempts,
				isFlagged, notes);

	}

	/**
	 * @param loginEvent
	 * @param fraudScore
	 */
	public void saveCurrentLoginIntoHistory(LoginEvent loginEvent, FraudScore fraudScore) {
		LoginHistoryEntity loginHistoryEntity = new LoginHistoryEntity();

		loginHistoryEntity.setDevice(loginEvent.getDeviceId());

		loginHistoryEntity.setIpaddress(loginEvent.getIpAddress());
		loginHistoryEntity.setLocation(loginEvent.getLocation());

		loginHistoryEntity.setTimestamp(loginEvent.getTimestamp());
		loginHistoryEntity.setUserId(loginEvent.getUserId());
		boolean flagged = false;
		if (fraudScore != null) {
			if (fraudScore.getLevel() == FraudScore.RiskLevel.HIGH) {
				flagged = true;
			}
			loginHistoryEntity.setRiskLevel(fraudScore.getLevel().name());
			loginHistoryEntity.setScore(fraudScore.getScore());
		}
		loginHistoryEntity.setFlagged(flagged);
		loginHistoryRepository.save(loginHistoryEntity);
	}
}
