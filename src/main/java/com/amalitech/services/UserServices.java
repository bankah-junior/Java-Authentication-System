package com.amalitech.services;

import com.amalitech.enumerators.Roles;
import com.amalitech.interfaces.AuthInterface;
import com.amalitech.models.UserModel;
import com.amalitech.utils.FileUtils;
import com.amalitech.utils.PasswordUtils;
import com.amalitech.utils.exceptions.UserInputsException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static com.amalitech.utils.RegexValidatorUtils.*;

public class UserServices implements AuthInterface {
    private static final String USERS_FILE = "src/database/users_data.json";
    private final List<UserModel> users;

    public UserServices() {
        this.users = new ArrayList<>();
        loadUsers();
    }

    public List<UserModel> getUsers() {
        return users;
    }

    @Override
    public UserModel login(String email, String password) {
        if (email == null || password == null) {
            throw new UserInputsException("Email and password cannot be null.");
        }
        if (!isValidEmail(email)) {
            throw new UserInputsException("Invalid email format.");
        }
        for (UserModel user : users) {
            if (user.getEmail().equals(email)) {
                if (PasswordUtils.verifyPassword(password, user.getPassword()))
                    return user;
                else
                    throw new UserInputsException("Incorrect Password!!");
            }
        }
        return null;
    }

    @Override
    public UserModel register(String username, String password, String email, Roles role) {
        if (email == null || password == null || username == null || role == null) {
            throw new UserInputsException("Email, password, username, and role cannot be null.");
        }
        if (!isValidEmail(email)) {
            throw new UserInputsException("Invalid email format.");
        }
        if (!isValidPassword(password)) {
            throw new UserInputsException("Password must be at least 8 characters long, " +
                    "contain at least one uppercase and lowercase letter, " +
                    "one digit, and one special character");
        }
        if (!isValidUsername(username)) {
            throw new UserInputsException("Username must be 3-60 characters long and can contain letters, numbers, dots, underscores, and hyphens.");
        }
        if (!isValidRole(role.name())) {
            throw new UserInputsException("Role must be either \"USER\" or \"ADMIN\".");
        }
        for (UserModel user : users) {
            if (user.getEmail().equals(email)) {
                throw new UserInputsException("Email already exists.");
            }
        }

        String hashedPassword = PasswordUtils.hashPassword(password);

        UserModel newUser = new UserModel(UUID.randomUUID().toString(), username, hashedPassword, email, role);
        users.add(newUser);
        saveUsers();
        return newUser;
    }

    @Override
    public boolean logout(String username) {
        return true;
    }

    /**
     * Loads users from the users data file.
     */
    public void loadUsers() {
        try {
            users.clear(); // prevent duplicates

            List<String> lines = FileUtils.readAllLines(USERS_FILE);
            StringBuilder jsonObject = new StringBuilder();

            for (String line : lines) {
                line = line.trim();

                if (line.startsWith("{")) {
                    jsonObject.setLength(0);
                }

                if (!line.equals("[") && !line.equals("]")) {
                    jsonObject.append(line);
                }

                if (line.endsWith("},") || line.endsWith("}")) {
                    Map<String, String> values =
                            FileUtils.parseJsonObject(jsonObject.toString());

                    UserModel user = new UserModel(
                            values.get("userid"),
                            values.get("username"),
                            values.get("password"),
                            values.get("email"),
                            Roles.valueOf(values.get("role"))
                    );

                    users.add(user);
                }
            }

        } catch (Exception e) {
            System.err.println("Error: Failed to load users from file.");
        }
    }

    /**
     * Saves users to the users data file.
     */
    public void saveUsers() {
        try {
            List<String> jsonLines = new ArrayList<>();
            jsonLines.add("[");

            for (int i = 0; i < users.size(); i++) {
                String json = users.get(i).toJSON();
                if (i < users.size() - 1) {
                    json += ",";
                }
                jsonLines.add(json);
            }

            jsonLines.add("]");
            FileUtils.writeAllLines(USERS_FILE, jsonLines);

        } catch (IOException e) {
            System.err.println("Error: Failed to save users to file.");
        }
    }

    public void printUsers() {
        if (users == null || users.isEmpty()) {
            System.out.println("No users found.");
            return;
        }
        for (UserModel user : users) {
            System.out.println(user.toString());
        }
    }
}
