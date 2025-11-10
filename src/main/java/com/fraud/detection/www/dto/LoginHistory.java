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
package com.fraud.detection.www.dto;
import java.time.Instant;
import java.util.Set;

public class LoginHistory {

    private String userId;
    private Set<String> devices;
    private Set<String> locations;
    private Set<Instant> loginTimestamps;
    private String lastKnownLocation;
    private String lastKnownDevice;
    private int recentLoginAttempts;
    private boolean isFlaggedAlready;
    private String notes;

    public LoginHistory() {}

    public LoginHistory(String userId, Set<String> devices, Set<String> locations,
    		Set<Instant> loginTimestamps, String lastKnownLocation,
                        String lastKnownDevice, int recentLoginAttempts, boolean isFlaggedAlready, String notes) {
        this.userId = userId;
        this.devices = devices;
        this.locations = locations;
        this.loginTimestamps = loginTimestamps;
        this.lastKnownLocation = lastKnownLocation;
        this.lastKnownDevice = lastKnownDevice;
        this.recentLoginAttempts = recentLoginAttempts;
        this.isFlaggedAlready = isFlaggedAlready;
        this.notes = notes;
    }

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public Set<String> getDevices() {
		return devices;
	}

	public void setDevices(Set<String> devices) {
		this.devices = devices;
	}

	public Set<String> getLocations() {
		return locations;
	}

	public void setLocations(Set<String> locations) {
		this.locations = locations;
	}

	public Set<Instant> getLoginTimestamps() {
		return loginTimestamps;
	}

	public void setLoginTimestamps(Set<Instant> loginTimestamps) {
		this.loginTimestamps = loginTimestamps;
	}

	public String getLastKnownLocation() {
		return lastKnownLocation;
	}

	public void setLastKnownLocation(String lastKnownLocation) {
		this.lastKnownLocation = lastKnownLocation;
	}

	public String getLastKnownDevice() {
		return lastKnownDevice;
	}

	public void setLastKnownDevice(String lastKnownDevice) {
		this.lastKnownDevice = lastKnownDevice;
	}

	public int getRecentLoginAttempts() {
		return recentLoginAttempts;
	}

	public void setRecentLoginAttempts(int recentLoginAttempts) {
		this.recentLoginAttempts = recentLoginAttempts;
	}

	public boolean isFlaggedAlready() {
		return isFlaggedAlready;
	}

	public void setFlaggedAlready(boolean isFlaggedAlready) {
		this.isFlaggedAlready = isFlaggedAlready;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

    

    
}