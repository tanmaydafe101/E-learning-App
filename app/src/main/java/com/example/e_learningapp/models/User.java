package com.example.e_learningapp.models;

import java.io.Serializable;

public class User implements Serializable {
    private int id;
    private String name;
    private String email;
    private String phone;
    private String dob;
    private String user_id;
    private String role;
    private String profile_image;

    public User(int id, String name, String email, String phone, String dob, String user_id, String role, String profile_image) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.dob = dob;
        this.user_id = user_id;
        this.role = role;
        this.profile_image = profile_image;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getDob() { return dob; }
    public String getUserId() { return user_id; }
    public String getRole() { return role; }
    public String getProfileImage() { return profile_image; }
}
