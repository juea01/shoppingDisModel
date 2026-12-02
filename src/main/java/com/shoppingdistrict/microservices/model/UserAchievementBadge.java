package com.shoppingdistrict.microservices.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

@Entity
public class UserAchievementBadge {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // note this approach doesn't allow batch processing
	@Column(name = "id")
	private int id;

	@Enumerated(EnumType.STRING)
	@Column(length = 20, name = "state", nullable = false)
    private BadgeState state;
	
	@ManyToOne()  // No OneToMany relationship regarding to this association has not been added on AchievementBadgeDefinition Entity class.
	@JoinColumn(name = "achievement_id")
	private AchievementBadgeDefinition definition;

    @Column(name = "current_value")
    private int currentValue;
    
    @ManyToOne(fetch = FetchType.LAZY) // No OneToMany relationship regarding to this association has not been added on Users Entity class.
	@JoinColumn(name = "user_id")
	private Users user;

    @Column(name = "earned_at", columnDefinition = "TIMESTAMP DEFAULT NULL")
	private Timestamp earnedAt;
	
	@Column(name = "progress_percent", precision = 10, scale = 2)
	private BigDecimal progressPercent;

	public UserAchievementBadge() {

	}

	public UserAchievementBadge(int id, BadgeState state, AchievementBadgeDefinition definition, int currentValue,
			Users user, Timestamp earnedAt, BigDecimal progressPercent) {
		super();
		this.id = id;
		this.state = state;
		this.definition = definition;
		this.currentValue = currentValue;
		this.user = user;
		this.earnedAt = earnedAt;
		this.progressPercent = progressPercent;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public BadgeState getState() {
		return state;
	}

	public void setState(BadgeState state) {
		this.state = state;
	}

	public AchievementBadgeDefinition getDefinition() {
		return definition;
	}

	public void setDefinition(AchievementBadgeDefinition definition) {
		this.definition = definition;
	}

	public int getCurrentValue() {
		return currentValue;
	}

	public void setCurrentValue(int currentValue) {
		this.currentValue = currentValue;
	}

	public Users getUser() {
		return user;
	}

	public void setUser(Users user) {
		this.user = user;
	}

	public Timestamp getEarnedAt() {
		return earnedAt;
	}

	public void setEarnedAt(Timestamp earnedAt) {
		this.earnedAt = earnedAt;
	}

	public BigDecimal getProgressPercent() {
		return progressPercent;
	}

	public void setProgressPercent(BigDecimal progressPercent) {
		this.progressPercent = progressPercent;
	}
	
}
