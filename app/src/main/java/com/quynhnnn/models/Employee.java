package com.quynhnnn.models;

import androidx.annotation.NonNull;

import java.io.Serializable;

public class Employee implements Serializable {
    private String id;
    private String name;

    public Employee(String id, String name, String phone, String address) {
        this(id, name, phone);
        this.address = address;
    }

    private String phone;
    private String address;

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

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
