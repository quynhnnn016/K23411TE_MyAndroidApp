package com.quynhnnn.models;

import java.io.Serializable;

public class Province implements Serializable {
    private String id;
    private String name;

    public Province() {
    }

    public Province(String id, String name) {
        this.id = id;
        this.name = name;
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

    @Override
    public String toString() {
        return name; // This is used by ArrayAdapter to display the name in ListView
    }
}
