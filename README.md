# maven2 Java Web Application

This project is a Java web application using Maven as the build tool. It follows the Model-View-Controller (MVC) pattern, uses Java 1.8, and demonstrates OAuth2 login with Google. After login, it displays the user's id, email, verified_email, and name.

## Features
- Java 1.8
- Maven build tool
- MVC architecture
- POJO for login example
- OAuth2 login with Google
- CLIENT ID, CLIENT SECRET, and REDIRECT URI are configured in `web.xml`
- User info displayed after successful login

## OAuth2 Configuration
- Authorization URL: https://accounts.google.com/o/oauth2/auth
- Redirect URI: http://localhost:8080/maven2/callback
- Client ID: 469397192090-gjevgcrhmrtuuiajm7amdu9vo79v3bk1.apps.googleusercontent.com
- Client Secret: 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

## How to Run
1. Build the project with Maven: `mvn clean package`
2. Deploy the generated WAR file to a servlet container (e.g., Tomcat)
3. Access the application at http://localhost:8080/maven2

---

This README will be updated as the project is scaffolded and implemented.
