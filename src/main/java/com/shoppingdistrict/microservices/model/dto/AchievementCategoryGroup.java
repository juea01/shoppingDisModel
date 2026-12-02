package com.shoppingdistrict.microservices.model.dto;

import java.util.List;

import com.shoppingdistrict.microservices.model.AchievementCategory;
import com.shoppingdistrict.microservices.model.UserAchievementBadge;

public class AchievementCategoryGroup {

	private AchievementCategory category;
	private String label;

	private List<UserAchievementBadge> earnedBadges;
	private List<UserAchievementBadge> inProgressBadges;
	private List<UserAchievementBadge> lockedBadges;
	
	public AchievementCategoryGroup() {
		
	}
	
	public AchievementCategoryGroup(AchievementCategory category, String label, List<UserAchievementBadge> earnedBadges,
			List<UserAchievementBadge> inProgressBadges, List<UserAchievementBadge> lockedBadges) {
		super();
		this.category = category;
		this.label = label;
		this.earnedBadges = earnedBadges;
		this.inProgressBadges = inProgressBadges;
		this.lockedBadges = lockedBadges;
	}

	public AchievementCategory getCategory() {
		return category;
	}

	public void setCategory(AchievementCategory category) {
		this.category = category;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public List<UserAchievementBadge> getEarnedBadges() {
		return earnedBadges;
	}

	public void setEarnedBadges(List<UserAchievementBadge> earnedBadges) {
		this.earnedBadges = earnedBadges;
	}

	public List<UserAchievementBadge> getInProgressBadges() {
		return inProgressBadges;
	}

	public void setInProgressBadges(List<UserAchievementBadge> inProgressBadges) {
		this.inProgressBadges = inProgressBadges;
	}

	public List<UserAchievementBadge> getLockedBadges() {
		return lockedBadges;
	}

	public void setLockedBadges(List<UserAchievementBadge> lockedBadges) {
		this.lockedBadges = lockedBadges;
	}
	

}
