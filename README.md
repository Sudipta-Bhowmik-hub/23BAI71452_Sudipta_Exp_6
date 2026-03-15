# jwt-demo

## Project: JWT Authentication Demo (Spring Boot)

This repository demonstrates a basic JWT authentication flow using Spring Boot.
It includes:

- `POST /login` → Accepts username/password and returns a JWT token
- `GET /protected` → Protected endpoint that requires a valid JWT token
- `POST /logout` → Invalidates a token via an in-memory blacklist (demo only)

## How to Run

1. Ensure you have Java 17+ and Maven installed.
2. From the project root, run:

```bash
mvn clean package
mvn spring-boot:run
```

The application will start on **http://localhost:8082**.

## How to Test (Postman)

### 1) Login (get token)
- Method: `POST`
- URL: `http://localhost:8082/login`
- Headers: `Content-Type: application/json`
- Body:
```json
{
  "username": "admin",
  "password": "admin123"
}
```

Response will include a JSON object containing the JWT token.

### 2) Call Protected Route
- Method: `GET`
- URL: `http://localhost:8082/protected`
- Headers:
  - `Authorization: Bearer <token>`

### 3) Logout (invalidate token)
- Method: `POST`
- URL: `http://localhost:8082/logout`
- Headers:
  - `Authorization: Bearer <token>`

## Screenshots
Screenshots demonstrating the flow are stored in `screenshots/`:
- `1_login_success.svg` – login request
- `2_token_received.svg` – token in response
- `3_protected_route_access.svg` – access protected route with token

## Notes
- This demo uses an in-memory token blacklist; restarting the app will reset it.
- The JWT secret is hardcoded and should not be used in production.

---

### Push to GitHub
To push this repository to GitHub as `23BAI71452_Sudipta_Exp-6`:

```bash
git remote add origin https://github.com/<your-username>/23BAI71452_Sudipta_Exp-6.git
git branch -M main
git push -u origin main
```

`https://github.com/Sudipta-Bhowmik-hub/23BAI71452_Sudipta_Exp_6` - GitHub username.
