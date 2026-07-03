# 💬 Real-Time Chat Application

Full-stack chat app built with **React.js + Spring Boot + WebSocket (STOMP) + MySQL**

---

## 🗂️ Project Structure

```
chat-app/
├── backend/        → Spring Boot (Java 17)
└── frontend/       → React.js
```

---

## ⚙️ Prerequisites

| Tool        | Version  | Download |
|-------------|----------|----------|
| Java JDK    | 17+      | https://adoptium.net |
| Maven       | 3.8+     | https://maven.apache.org |
| Node.js     | 18+      | https://nodejs.org |

---

## 🗄️ Database

Uses **H2 in-memory database** — no installation or setup required.
Tables are auto-created on every startup.

Access the H2 web console at → http://localhost:8080/h2-console
```
JDBC URL:  jdbc:h2:mem:chatappdb
Username:  sa
Password:  (leave blank)
```

> ⚠️ Data resets on every restart (in-memory). For persistence use `jdbc:h2:file:./chatappdb` in application.properties.

---

## 🚀 Run Backend

```bash
cd chat-app/backend
mvn spring-boot:run
```

Backend runs at → http://localhost:8080

---

## 🚀 Run Frontend

```bash
cd chat-app/frontend
npm install
npm start
```

Frontend runs at → http://localhost:3000

---

## 🔌 API Endpoints

### Auth
| Method | URL                  | Description     |
|--------|----------------------|-----------------|
| POST   | /api/auth/register   | Register user   |
| POST   | /api/auth/login      | Login user      |

### Users
| Method | URL                        | Description        |
|--------|----------------------------|--------------------|
| GET    | /api/users                 | Get all users      |
| GET    | /api/users/search?keyword= | Search users       |
| PUT    | /api/users/{id}/offline    | Set user offline   |

### Chat
| Method | URL                              | Description           |
|--------|----------------------------------|-----------------------|
| GET    | /api/chat/history/{uid}/{oid}    | Private chat history  |
| GET    | /api/chat/group/{groupId}        | Group chat history    |

### Groups
| Method | URL                        | Description         |
|--------|----------------------------|---------------------|
| POST   | /api/groups                | Create group        |
| GET    | /api/groups/user/{userId}  | Get user's groups   |

---

## 🔌 WebSocket Endpoints

| Destination            | Description              |
|------------------------|--------------------------|
| /app/chat.private      | Send private message     |
| /app/chat.group        | Send group message       |
| /user/{id}/queue/messages | Receive private msg   |
| /topic/group/{id}      | Receive group message    |

---

## ✅ Features

- JWT Authentication (Register / Login)
- Real-time messaging via WebSocket + STOMP
- Private one-to-one chat
- Group chat with member management
- Online / Offline status
- Chat history from database
- User search
- Responsive UI with Bootstrap 5

---

## 🧪 Test with Postman

**Register:**
```json
POST http://localhost:8080/api/auth/register
{
  "name": "Alice",
  "email": "alice@test.com",
  "password": "password123"
}
```

**Login:**
```json
POST http://localhost:8080/api/auth/login
{
  "email": "alice@test.com",
  "password": "password123"
}
```
Copy the `token` from response → use as `Bearer <token>` in Authorization header.

---

## 📄 Resume Description

> Developed a Real-Time Chat Application using React.js, Spring Boot, WebSocket (STOMP), and MySQL.
> Implemented JWT authentication, private and group messaging, online/offline status tracking,
> and persistent chat history with a responsive Bootstrap UI.
