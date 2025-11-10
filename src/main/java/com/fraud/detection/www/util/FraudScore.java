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
package com.fraud.detection.www.util;

/**
 * 
 */
public class FraudScore {
    public enum RiskLevel { LOW, MEDIUM, HIGH }

    private int score;
    private RiskLevel level;
    private String recommendation;

    public FraudScore(int score) {
        this.score = score;
        this.level = classify(score);
        this.recommendation = recommend(level);
    }

    private RiskLevel classify(int score) {
        if (score < 30) return RiskLevel.LOW;
        else if (score < 70) return RiskLevel.MEDIUM;
        else return RiskLevel.HIGH;
    }

    private String recommend(RiskLevel level) {
        return switch (level) {
            case LOW -> "ALLOW";
            case MEDIUM -> "FLAG";
            case HIGH -> "BLOCK";
        };
    }

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	public RiskLevel getLevel() {
		return level;
	}

	public void setLevel(RiskLevel level) {
		this.level = level;
	}

	public String getRecommendation() {
		return recommendation;
	}

	public void setRecommendation(String recommendation) {
		this.recommendation = recommendation;
	}
    
    

    // Getters
}