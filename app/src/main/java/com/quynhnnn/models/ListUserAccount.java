package com.quynhnnn.models;

import java.util.ArrayList;

public class ListUserAccount {
    public static ArrayList<UserAccount> getUserAccount() {
        ArrayList<UserAccount> database = new ArrayList<>();
        database.add(new UserAccount("admin", "123", "Administrator",
                "Nhu Quynh", true));
        database.add(new UserAccount("employee", "123", "Employee",
                "Employee", false));
        database.add(new UserAccount("guest", "123", "Guest",
                "Guest", false));
        return database;
    }
    public static UserAccount login(String username, String password)
    {
        //step 1: query database
        ArrayList<UserAccount> database = getUserAccount();
        //step 2: check username & password
        for (UserAccount acc : database)
        {
            if (acc.getUsername().equalsIgnoreCase(username) && acc.getPassword().equals(password))
            {
                return acc;
            }
        }
        return null;
    }
}
