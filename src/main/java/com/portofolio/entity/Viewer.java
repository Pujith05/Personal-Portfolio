package com.portofolio.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "viewers")
public class Viewer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    private int user_id;
    
    private String password;

    // Default constructor
    public Viewer() {
    }

    // Parameterized constructor
    public Viewer(String name, String email, int user_id, String password) {
        this.name = name;
        this.email = email;
        this.user_id = user_id;
        this.password = password;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "Viewer [id=" + id + ", name=" + name + ", email=" + email + ", user_id=" + user_id + ", password=" + password + "]";
    }
}
