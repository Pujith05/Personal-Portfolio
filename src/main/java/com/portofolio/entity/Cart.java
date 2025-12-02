package com.portofolio.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cart")
public class Cart {

    @Override
	public String toString() {
		return "Cart [id=" + id + ", itemName=" + itemName + ", itemLink=" + itemLink + ", imageUrl=" + imageUrl
				+ ", type=" + type + ", user_id=" + user_id + "]";
	}

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String itemName;

    @Column(length = 255)
    private String itemLink;

    @Column(length = 255)
    private String imageUrl;
    
    private String type;

    private int user_id;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getItemName() {
		return itemName;
	}

	public void setItemName(String itemName) {
		this.itemName = itemName;
	}

	public String getItemLink() {
		return itemLink;
	}

	public void setItemLink(String itemLink) {
		this.itemLink = itemLink;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public int getUser_id() {
		return user_id;
	}

	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}

	
	
    // Getters and Setters
}
