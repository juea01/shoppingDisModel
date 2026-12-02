package com.shoppingdistrict.microservices.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class AchievementBadgeDefinition {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // note this approach doesn't allow batch processing
	@Column(name = "id")
	private int id;

	@Enumerated(EnumType.STRING)
	@Column(length = 20, name = "category", nullable = false)
    private AchievementCategory category;
	
	@Column(length = 100, name = "title", nullable = false)
    private String title;

    @Column(length = 100, name = "icon", nullable = false)
    private String icon;

    @Column(name = "threshold")
    private int threshold;

    @Column(name = "requirement_label", length = 255, nullable = false)
    private String requirementLabel;

    @Column(length = 500, nullable = false)
    private String motivation;

    @Column(name = "brief_awarded_reason",
            length = 500, nullable = false)
    private String briefAwardedReason;

    @Column(name = "detail_awarded_reason",
    		length = 1000, nullable = false)
    private String detailAwardedReason;

	public AchievementBadgeDefinition() {

	}

	
	public AchievementBadgeDefinition(int id, AchievementCategory category, String title, String icon, int threshold,
			String requirementLabel, String motivation, String briefAwardedReason, String detailAwardedReason) {
		super();
		this.id = id;
		this.category = category;
		this.title = title;
		this.icon = icon;
		this.threshold = threshold;
		this.requirementLabel = requirementLabel;
		this.motivation = motivation;
		this.briefAwardedReason = briefAwardedReason;
		this.detailAwardedReason = detailAwardedReason;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public AchievementCategory getCategory() {
		return category;
	}


	public void setCategory(AchievementCategory category) {
		this.category = category;
	}


	public String getTitle() {
		return title;
	}


	public void setTitle(String title) {
		this.title = title;
	}


	public String getIcon() {
		return icon;
	}


	public void setIcon(String icon) {
		this.icon = icon;
	}


	public int getThreshold() {
		return threshold;
	}


	public void setThreshold(int threshold) {
		this.threshold = threshold;
	}


	public String getRequirementLabel() {
		return requirementLabel;
	}


	public void setRequirementLabel(String requirementLabel) {
		this.requirementLabel = requirementLabel;
	}


	public String getMotivation() {
		return motivation;
	}


	public void setMotivation(String motivation) {
		this.motivation = motivation;
	}


	public String getBriefAwardedReason() {
		return briefAwardedReason;
	}


	public void setBriefAwardedReason(String briefAwardedReason) {
		this.briefAwardedReason = briefAwardedReason;
	}


	public String getDetailAwardedReason() {
		return detailAwardedReason;
	}


	public void setDetailAwardedReason(String detailAwardedReason) {
		this.detailAwardedReason = detailAwardedReason;
	}
	
}
