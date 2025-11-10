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
package com.fraud.detection.www.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.fraud.detection.www.entity.LoginHistoryEntity;

/**
 * 
 */
@Repository
public interface LoginHistoryRepository extends JpaRepository<LoginHistoryEntity, Long> {

	List<LoginHistoryEntity> findByUserId(String userId);

	@Query("SELECT l FROM LoginHistoryEntity l WHERE l.userId IN ("
			+ "SELECT DISTINCT f.userId FROM LoginHistoryEntity f WHERE f.flagged = true)")
	List<LoginHistoryEntity> findAllHistoryOfFlaggedUsers();
	
	
	@Query(value="SELECT * FROM Login_History WHERE user_Id = :userId ORDER BY id DESC limit 1", nativeQuery=true)
	LoginHistoryEntity getLatestByUserId(@Param("userId") String userId);
}
