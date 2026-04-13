# Cinema Management System

A cinema management system based on a front-end and back-end separation architecture, providing comprehensive functionality for managing movies, theaters, sessions, orders, and users.

## Project Architecture

```
├── cinema-admin-frontend    # Cinema Admin Frontend (Vue + Element UI)
├── cinema-backend          # Back-end Service (Spring Boot + MyBatis + Shiro)
└── cinema-user-frontend    # User Frontend (Vue + Element UI)
```

## Technology Stack

### Back-end
- **Spring Boot** - Application framework
- **MyBatis** - Data persistence framework
- **Shiro** - Authorization and authentication framework
- **JWT** - Token-based authentication
- **Quartz** - Scheduled task scheduling
- **MySQL** - Database

### Front-end
- **Vue.js** - Progressive front-end framework
- **Element UI** - UI component library
- **Axios** - HTTP request library
- **Vue Router** - Routing management
- **Vuex** - State management

## Functional Modules

### Admin Backend (cinema-admin-frontend)
- 🎬 Movie Management - Maintain movie information and categorization
- 🏠 Theater Management - Manage theater information and seat configurations
- 📅 Session Management - Schedule showtimes
- 🎟 Order Management - Query and process orders
- 👥 User Management - Manage system users
- 🔐 Role Permissions - Assign permissions
- 🏢 Cinema Management - Maintain cinema information

### User Frontend (cinema-user-frontend)
- 🎥 Movie Browser - Browse currently showing, upcoming, and classic movies
- 🔍 Movie Search - Search by keywords
- 💺 Seat Selection - Online seat selection
- 📱 Order Payment - Create and pay for orders
- 📋 Order Management - Query and cancel orders
- 🏆 Box Office Rankings - Total, domestic, and overseas box office rankings
- 👤 Personal Center - Manage user information

## Project Structure

### Back-end Structure
```
cinema-backend/
├── src/main/java/com/Yuxuan/cm/
│   ├── BackendApplication.java          # Main application class
│   ├── common/                          # Common components
│   │   ├── config/                     # Configuration classes (CORS, Quartz, Shiro)
│   │   ├── constant/                   # Constant definitions
│   │   ├── exception/                  # Exception handling
│   │   ├── file/                       # File upload utilities
│   │   ├── page/                       # Pagination utilities
│   │   ├── response/                   # Unified response format
│   │   └── utils/                      # Utility classes
│   ├── controller/                     # Controller layer
│   ├── domain/                         # Entity classes
│   ├── mapper/                         # Data access layer
│   └── service/                        # Business logic layer
└── src/main/resources/
    ├── mapper/                         # MyBatis XML mapping files
    └── application.yml                 # Application configuration
```

### Front-end Structure
```
cinema-admin-frontend/  /  cinema-user-frontend/
├── src/
│   ├── assets/           # Static resources
│   ├── components/       # Common components
│   ├── plugins/         # Plugin configurations
│   ├── router/           # Routing configuration
│   ├── store/           # State management
│   ├── views/           # Page views
│   ├── App.vue          # Root component
│   └── main.js          # Entry file
└── public/              # Public resources
```

## Quick Start

### Environment Requirements
- JDK 1.8+
- Maven 3.6+
- Node.js 14+
- MySQL 5.7+

### Back-end Configuration

1. Create database and import data:
```sql
CREATE DATABASE cinema DEFAULT CHARACTER SET utf8mb4;
# Import the DB_Cinema.sql file
```

2. Modify the database configuration in `cinema-backend/src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/cinema
    username: your_username
    password: your_password
```

3. Start the back-end service:
```bash
cd cinema-backend
mvn spring-boot:run
```

### Start Admin Backend

```bash
cd cinema-admin-frontend
npm install
npm run serve
```

### Start User Frontend

```bash
cd cinema-user-frontend
npm install
npm run serve
```

## API Endpoints

| Module | Endpoint | Description |
|--------|----------|-------------|
| User   | /sysUser/login | User login |
| User   | /sysUser/register | User registration |
| Movie  | /sysMovie/find | Movie list |
| Movie  | /sysMovie/find/rankingList | Box office rankings |
| Theater| /sysHall | Theater management |
| Session| /sysSession | Session management |
| Order  | /sysBill | Order management |
| Cinema | /sysCinema | Cinema information |

## Scheduled Tasks

The system integrates Quartz scheduled tasks to automatically cancel orders that remain unpaid beyond the timeout period.

## Security Features

- JWT Token authentication
- Shiro permission control
- Password salted encryption storage
- CORS cross-origin configuration

## License

This project is for learning and communication purposes only.