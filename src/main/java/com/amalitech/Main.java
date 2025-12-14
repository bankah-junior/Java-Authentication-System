package com.amalitech;

import com.amalitech.services.UserServices;

public class Main {
    public static void main(String[] args) {
        UserServices userServices = new UserServices();
        userServices.loadUsers();
        userServices.printUsers();
    }
}