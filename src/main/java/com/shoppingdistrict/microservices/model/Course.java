package com.shoppingdistrict.microservices.model;

import java.sql.Timestamp;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.validation.constraints.Size;

import org.hibernate.annotations.Type;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Course {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // note this approach doesn't allow batch processing
	@Column(name = "id")
	private int id;

	@Column(name = "category")
	@Size(min = 3, max = 30, message = "Category should have at least 3 characters and no more than 30 characters")
	private String category;

	@Column(name = "sub_category")
	@Size(min = 2, max = 30, message = "Sub Category should have at least 2 characters and no more than 30 characters")
	private String subCategory;

	@Column(name = "level")
	private int level;
	
	@Column(name="image_location")
	private String imageLocation;

	@Column(name = "title")
	@Size(min = 3, max = 30, message = "Title should have at least 3 characters and no more than 30 characters")
	private String title;
	
	@Column(name = "description")
	@Size(min = 5, max = 250, message = "Description should have at least 5 characters and no more than 250 characters")
	private String description;

	@Column(name = "premium")
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private boolean premium;

	@Column(name = "is_publish")
	@Type(type = "org.hibernate.type.NumericBooleanType")
	private boolean isPublish;
	
	@Column(name = "creationdate", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
	private Timestamp publishDate;

	@Column(name = "lasteditdate", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP")
	private Timestamp lastEditDate;

	/**
	 * This way "mappedBy" only create relationship column in Articles, not here,
	 */
	@OneToMany(mappedBy = "course")
    @JsonIgnore 
	private List<Articles> articles;
	
	@OneToMany(mappedBy = "course")
    @JsonIgnore 
	private List<UserCourse> userCourses;

	@ManyToOne(fetch = FetchType.LAZY) // Lazy should be here to avoid loops of calling user and subject indefinitely
	@JoinColumn(name = "author_id")
	private Users user;
	
	@Column(name = "experience_point")
	private int experiencePoint;

	public Course() {

	}

	public Course(int id,
			@Size(min = 3, max = 30, message = "Category should have at least 3 characters and no more than 30 characters") String category,
			@Size(min = 2, max = 30, message = "Sub Category should have at least 2 characters and no more than 30 characters") String subCategory,
			int level, String imageLocation, int experiencePoint, Timestamp publishDate, Timestamp lastEditDate,
			@Size(min = 3, max = 30, message = "Title should have at least 3 characters and no more than 30 characters") String title,
			@Size(min = 5, max = 250, message = "Description should have at least 5 characters and no more than 250 characters") String description,
			boolean premium, boolean isPublish, List<Articles> articles, List<UserCourse> userCourses, Users user) {
		super();
		this.id = id;
		this.category = category;
		this.subCategory = subCategory;
		this.level = level;
		this.imageLocation = imageLocation;
		this.experiencePoint = experiencePoint;
		this.title = title;
		this.description = description;
		this.premium = premium;
		this.isPublish = isPublish;
		this.publishDate = publishDate;
		this.lastEditDate = lastEditDate;
		this.articles = articles;
		this.userCourses = userCourses;
		this.user = user;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getSubCategory() {
		return subCategory;
	}

	public void setSubCategory(String subCategory) {
		this.subCategory = subCategory;
	}

	public int getLevel() {
		return level;
	}

	public void setLevel(int level) {
		this.level = level;
	}
	
	public String getImageLocation() {
		return imageLocation;
	}

	public void setImageLocation(String imageLocation) {
		this.imageLocation = imageLocation;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public boolean isPremium() {
		return premium;
	}

	public void setPremium(boolean premium) {
		this.premium = premium;
	}

	public boolean isPublish() {
		return isPublish;
	}

	public void setPublish(boolean isPublish) {
		this.isPublish = isPublish;
	}


	public Users getUser() {
		return user;
	}

	public void setUser(Users user) {
		this.user = user;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public List<Articles> getArticles() {
		return articles;
	}

	public void setArticles(List<Articles> articles) {
		this.articles = articles;
	}

	public List<UserCourse> getUserCourses() {
		return userCourses;
	}

	public void setUserCourses(List<UserCourse> userCourses) {
		this.userCourses = userCourses;
	}
	
	public Timestamp getPublishDate() {
		return publishDate;
	}

	public Timestamp getLastEditDate() {
		return lastEditDate;
	}

	public void setPublishDate(Timestamp publishDate) {
		this.publishDate = publishDate;
	}

	public void setLastEditDate(Timestamp lastEditDate) {
		this.lastEditDate = lastEditDate;
	}

	public int getExperiencePoint() {
		return experiencePoint;
	}

	public void setExperiencePoint(int experiencePoint) {
		this.experiencePoint = experiencePoint;
	}
	
}
