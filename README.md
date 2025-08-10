# Okta SSO + Spring Boot (Java 21)

A clean starter to learn Single Sign-On (SSO) using **Okta** with **Spring Boot**. 
Includes **JWT validation**, **role-based access**, **Dockerfile**, and a **docker-compose** for local runs.

## 1) What this project does
- Redirects to Okta for login (OIDC)
- After login, the app receives JWT tokens
- Secures endpoints with roles/scopes:
  - `GET /`       → public
  - `GET /user`   → requires login + `profile` scope
  - `GET /admin`  → requires `ROLE_ADMIN`

## 2) Configure Okta
Create an app in Okta (OIDC Web), set redirect URI:
```
http://localhost:8080/login/oauth2/code/okta
```
Copy **Client ID** and **Client Secret** and put them into:
`src/main/resources/application.properties`.

## 3) Run locally
```
./mvnw spring-boot:run
# or
./mvnw clean package -DskipTests && java -jar target/*SNAPSHOT.jar
```

## 4) Docker
```
docker build -t okta-sso-spring-boot .
docker run -p 8080:8080 okta-sso-spring-boot
```

## 5) docker-compose
```
version: '3.8'
services:
  app:
    build: .
    ports:
      - "8080:8080"
    environment:
      SPRING_SECURITY_OAUTH2_CLIENT_REGISTRATION_OKTA_CLIENT_ID: ${OKTA_CLIENT_ID}
      SPRING_SECURITY_OAUTH2_CLIENT_REGISTRATION_OKTA_CLIENT_SECRET: ${OKTA_CLIENT_SECRET}
      SPRING_SECURITY_OAUTH2_CLIENT_PROVIDER_OKTA_ISSUER_URI: https://dev-XXXX.okta.com/oauth2/default
```

Create a `.env` file:
```
OKTA_CLIENT_ID=YOUR_CLIENT_ID
OKTA_CLIENT_SECRET=YOUR_CLIENT_SECRET
```

Then run:
```
docker compose up --build
```

## 6) Test endpoints
- `GET http://localhost:8080/` → shows welcome
- `GET http://localhost:8080/user` → shows JWT claims after login
- `GET http://localhost:8080/admin` → only if your token has ADMIN role

## 7) Notes
- Java 21, Spring Boot 3.3.x
- JWT validated against Okta `issuer-uri` & JWKS
- Roles typically come from Okta **groups** mapped into a `roles`/`groups` claim.
