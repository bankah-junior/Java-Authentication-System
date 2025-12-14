
# Authentication-System

Short: Simple Java/Maven console authentication system that manages users in a JSON-backed file.

## Overview
This project provides a small authentication system written in Java, packaged with Maven. It implements user registration, login and simple role handling. Data is persisted as JSON in `database/users_data.json`. Utilities handle file I/O, password hashing, and input validation.

## Prerequisites
- JDK 17+ (or the version your `pom.xml` requires)
- Apache Maven 3.8+

## Build
- Build the project:
  ```bash
  mvn clean package
  ```

## Run
- Run from compiled classes:
  ```bash
  mvn -q exec:java -Dexec.mainClass="com.amalitech.Main"
  ```
  or after packaging:
  ```bash
  java -cp target/classes com.amalitech.Main
  ```

## Tests
- Run unit tests:
  ```bash
  mvn test
  ```

## Project layout
Top-level relevant folders:
- `src/main/java` — application code
- `src/main/resources` — (empty / future resources)
- `database` — persistent JSON storage (`users_data.json`)
- `src/test/java` — tests

Detailed `@src` structure (important files and responsibilities):

- `src/main/java/com/amalitech/Main.java`  
  Entry point. Orchestrates application start, reads console input and delegates to `UserServices`.

- `src/main/java/com/amalitech/enumerators/Roles.java`  
  Enum of application roles (e.g. `USER`, `ADMIN`). Used to assign and check permissions.

- `src/main/java/com/amalitech/interfaces/AuthInterface.java`  
  Authentication contract. Declares methods such as `register(...)`, `login(...)`, `logout()` (method names based on project). `UserServices` implements this interface.

- `src/main/java/com/amalitech/models/UserModel.java`  
  Data model for a user. Typical fields: `id`, `username`, `email`, `passwordHash`, `role`. Contains getters/setters and JSON serialization compatibility (if using a JSON library).

- `src/main/java/com/amalitech/services/UserServices.java`  
  Business logic for user management: register, authenticate, list users, validate unique usernames/emails, and interact with persistence via `FileUtils`. Catches and throws `UserInputsException` on invalid input.

- `src/main/java/com/amalitech/utils/FileUtils.java`  
  Reads/writes `database/users_data.json`. Responsible for converting between `List<UserModel>` and JSON. Ensure thread-safety / atomic writes if the app is extended.

- `src/main/java/com/amalitech/utils/PasswordUtils.java`  
  Password hashing and verification helpers. Use a secure algorithm (PBKDF2, bcrypt, or Argon2). Never store raw passwords.

- `src/main/java/com/amalitech/utils/RegexValidatorUtils.java`  
  Validation utilities for input formats (email, password rules). Centralizes regex patterns and validation error messages.

- `src/main/java/com/amalitech/utils/exceptions/UserInputsException.java`  
  Custom runtime/checked exception used to indicate input validation failures or business-rule violations during registration/login.

- `database/users_data.json`  
  JSON file used to persist registered users between runs. Keep backups or migrations if schema changes.


## Contributing
- Fork, branch per feature/bug, open PR with clear description and tests.
- Follow Java conventions and existing package layout.
- Run `mvn test` before submitting.

## License
Add your license to `LICENSE` and mention it here (e.g., MIT).  
If none, add a `LICENSE` file and update this section.


