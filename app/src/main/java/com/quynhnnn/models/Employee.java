package com.quynhnnn.models;

import androidx.annotation.NonNull;

public class Employee {
    private String id;
    private String name;
    private String phone;

    // Constructor đầy đủ đối số
    public Employee(String id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    // Constructor mặc định (không đối số)
    public Employee() {
    }

    // Getter và Setter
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

    // Hàm toString để kiểm thử
    @NonNull
    @Override
    public String toString() {
        return this.id + "-" + this.name + "-" + this.phone;
    }
}
