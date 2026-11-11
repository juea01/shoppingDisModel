package com.shoppingdistrict.microservices.model.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.shoppingdistrict.microservices.model.Course;

public class StudentDashboardViewModel {
	
	private Integer monthlyXp;
    private Integer monthlyLeaderboardRank;
    
    GamificationStreakSummary streakSummary;

    private Integer activeCourses;
    private Integer completedCourses;
    
    @JsonProperty("isNewLearner")
    private boolean isNewLearner;

    private List<GamificationActivityRecord> recentActivity;

    private List<Course> recommendedCourses;
    
    public StudentDashboardViewModel() {
    	
    }

	public Integer getMonthlyXp() {
		return monthlyXp;
	}

	public void setMonthlyXp(Integer monthlyXp) {
		this.monthlyXp = monthlyXp;
	}
	
	public GamificationStreakSummary getStreakSummary() {
		return streakSummary;
	}

	public void setStreakSummary(GamificationStreakSummary streakSummary) {
		this.streakSummary = streakSummary;
	}

	public Integer getMonthlyLeaderboardRank() {
		return monthlyLeaderboardRank;
	}

	public void setMonthlyLeaderboardRank(Integer monthlyLeaderboardRank) {
		this.monthlyLeaderboardRank = monthlyLeaderboardRank;
	}

	public Integer getActiveCourses() {
		return activeCourses;
	}

	public void setActiveCourses(Integer activeCourses) {
		this.activeCourses = activeCourses;
	}

	public Integer getCompletedCourses() {
		return completedCourses;
	}

	public void setCompletedCourses(Integer completedCourses) {
		this.completedCourses = completedCourses;
	}

	public boolean isNewLearner() {
		return isNewLearner;
	}

	public void setNewLearner(boolean isNewLearner) {
		this.isNewLearner = isNewLearner;
	}

	public List<GamificationActivityRecord> getRecentActivity() {
		return recentActivity;
	}

	public void setRecentActivity(List<GamificationActivityRecord> recentActivity) {
		this.recentActivity = recentActivity;
	}

	public List<Course> getRecommendedCourses() {
		return recommendedCourses;
	}

	public void setRecommendedCourses(List<Course> recommendedCourses) {
		this.recommendedCourses = recommendedCourses;
	}
    
}
