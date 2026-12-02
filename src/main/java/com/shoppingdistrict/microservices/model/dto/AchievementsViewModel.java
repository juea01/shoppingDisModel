package com.shoppingdistrict.microservices.model.dto;

import java.util.List;

public class AchievementsViewModel {

	private List<AchievementCategoryGroup> groups;

    private int totalEarned;
    private int totalBadges;

    private int monthlyXp;
    private int streakDays;

    private String profileUrl;

    public AchievementsViewModel() {
    	
    }
    
	public AchievementsViewModel(List<AchievementCategoryGroup> groups, int totalEarned, int totalBadges, int monthlyXp,
			int streakDays, String profileUrl) {
		super();
		this.groups = groups;
		this.totalEarned = totalEarned;
		this.totalBadges = totalBadges;
		this.monthlyXp = monthlyXp;
		this.streakDays = streakDays;
		this.profileUrl = profileUrl;
	}

	public List<AchievementCategoryGroup> getGroups() {
		return groups;
	}

	public void setGroups(List<AchievementCategoryGroup> groups) {
		this.groups = groups;
	}

	public int getTotalEarned() {
		return totalEarned;
	}

	public void setTotalEarned(int totalEarned) {
		this.totalEarned = totalEarned;
	}

	public int getTotalBadges() {
		return totalBadges;
	}

	public void setTotalBadges(int totalBadges) {
		this.totalBadges = totalBadges;
	}

	public int getMonthlyXp() {
		return monthlyXp;
	}

	public void setMonthlyXp(int monthlyXp) {
		this.monthlyXp = monthlyXp;
	}

	public int getStreakDays() {
		return streakDays;
	}

	public void setStreakDays(int streakDays) {
		this.streakDays = streakDays;
	}

	public String getProfileUrl() {
		return profileUrl;
	}

	public void setProfileUrl(String profileUrl) {
		this.profileUrl = profileUrl;
	}
	
}
