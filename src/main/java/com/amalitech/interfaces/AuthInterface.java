package com.amalitech.interfaces;

import com.amalitech.enumerators.Roles;
import com.amalitech.models.UserModel;

public interface AuthInterface {
    UserModel login(String email, String password);
    UserModel register(String username, String password, String email, Roles role);
    boolean logout(String username);
}
