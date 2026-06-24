package com.quynhnnn.models;

import java.io.Serializable;

public class MyContact implements Serializable {
    private String id;
    private String name;
    private String phone;
    private String email;

    public MyContact() {
    }

    // Constructor đầy đủ cho Firebase
    public MyContact(String id, String name, String phone, String email) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    // Constructor phụ để tương thích với MyContactDAO (danh bạ máy)
    public MyContact(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        // Định dạng hiển thị giống Ảnh 3
        return (id != null ? id : "No ID") + "\n{phone=" + phone + ", name=" + name + ", email=" + email + "}";
    }
}
