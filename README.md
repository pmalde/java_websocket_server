# WebSocket Server

A secure WebSocket server built with Java 21 and Spring Boot 3.4.5, featuring JWT authentication.

## Features

- Java 21 with Spring Boot 3.4.5
- WebSocket support with JWT authentication
- Spring Security integration
- JWT token-based authentication
- REST API for token generation
- Gradle build system
- Authenticated message handling

## Prerequisites

- Java 21 or higher
- Gradle (or use the included wrapper)

## Building and Running

### Using Gradle Wrapper

```bash
# Build the project
./gradlew build

# Run the application
./gradlew bootRun
```

### Using Gradle (if installed)

```bash
# Build the project
gradle build

# Run the application
gradle bootRun
```

## Authentication

The WebSocket server requires JWT authentication. Follow these steps to connect:

### Step 1: Get Authentication Token

First, obtain a JWT token by calling the authentication API:

```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"password"}'
```

**Default Users:**
- Username: `admin`, Password: `password`
- Username: `user`, Password: `password`

The response will include a JWT token:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "username": "admin"
}
```

### Step 2: Connect to WebSocket with Token

Use the token in one of these ways:

**Option 1: Query Parameter**
```javascript
const token = 'YOUR_JWT_TOKEN';
const ws = new WebSocket(`ws://localhost:8080/ws?token=${token}`);
```

**Option 2: Authorization Header**
```javascript
const token = 'YOUR_JWT_TOKEN';
const ws = new WebSocket('ws://localhost:8080/ws', [], {
    headers: {
        'Authorization': `Bearer ${token}`
    }
});
```

### Testing the WebSocket Server

Once authenticated, you can test the WebSocket server:

**Browser Developer Tools:**
```javascript
// Get token first
const token = 'YOUR_JWT_TOKEN';
const ws = new WebSocket(`ws://localhost:8080/ws?token=${token}`);

ws.onopen = () => {
    console.log('Connected');
    ws.send('Hello, Server!');
};

ws.onmessage = (event) => {
    console.log('Received:', event.data);
};
```

### Expected Behavior

- Authenticate and receive JWT token
- Connect to `ws://localhost:8080/ws?token=YOUR_TOKEN`
- Send a message: "Hello, Server!"
- Receive response: "[username]: Hello, Server!"
- Unauthenticated connections will be rejected

## Project Structure

```
src/
├── main/
│   ├── java/com/example/websocketserver/
│   │   ├── WebSocketServerApplication.java  # Main application class
│   │   ├── WebSocketConfig.java            # WebSocket configuration
│   │   ├── WebSocketHandler.java           # WebSocket message handler
│   │   ├── controller/
│   │   │   └── AuthController.java         # Authentication API
│   │   ├── config/
│   │   │   └── SecurityConfig.java         # Spring Security configuration
│   │   └── security/
│   │       ├── JwtUtil.java                # JWT utility class
│   │       └── WebSocketAuthInterceptor.java # WebSocket auth interceptor
│   └── resources/
│       └── application.properties          # Application configuration
```

## Configuration

The server runs on port 8080 by default. You can configure settings in `src/main/resources/application.properties`:

```properties
server.port=8080
jwt.secret=websocket-secret-key-that-should-be-at-least-256-bits-long-for-HS256-algorithm
jwt.expiration=3600
```

**Important:** Change the `jwt.secret` in production to a secure, randomly generated key.

## Dependencies

- Spring Boot Starter WebSocket
- Spring Boot Starter Security
- JWT (jjwt) for token generation and validation
- Spring Boot Starter Test (for testing)
- Spring Security Test (for testing)

## License

This project is open source and available under the [MIT License](LICENSE).
