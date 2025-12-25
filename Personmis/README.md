# Personnel Management System (PersonMis)

A complete Personnel Management System built with Spring Boot 3.x + Vue 3 + MyBatis.

## Tech Stack

### Backend
- **Java 17+**
- **Spring Boot 3.2.0**
- **MyBatis 3.0.3** (Mapper XML/Annotations)
- **MySQL 5.7+**
- **Lombok**
- **PageHelper 1.4.7** (for pagination)

### Frontend
- **Vue 3** (Composition API)
- **Vite**
- **Pinia** (State Management)
- **Element Plus** (UI Components)
- **Axios** (HTTP Client)

## Project Structure

```
Personmis/
├── backend/                          # Spring Boot Backend
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/
│   │   │   │       └── personmis/
│   │   │   │           ├── PersonmisApplication.java
│   │   │   │           ├── config/          # Configuration classes
│   │   │   │           │   ├── MyBatisConfig.java
│   │   │   │           │   └── WebConfig.java
│   │   │   │           ├── controller/       # REST Controllers
│   │   │   │           │   ├── DepartmentController.java
│   │   │   │           │   ├── PositionController.java
│   │   │   │           │   ├── EmployeeController.java
│   │   │   │           │   ├── ProbationController.java
│   │   │   │           │   ├── JobTransferController.java
│   │   │   │           │   ├── ResignationController.java
│   │   │   │           │   └── ReportController.java
│   │   │   │           ├── service/          # Business Logic Layer
│   │   │   │           │   ├── DepartmentService.java
│   │   │   │           │   ├── PositionService.java
│   │   │   │           │   ├── EmployeeService.java
│   │   │   │           │   ├── ProbationService.java
│   │   │   │           │   ├── JobTransferService.java
│   │   │   │           │   ├── ResignationService.java
│   │   │   │           │   └── ReportService.java
│   │   │   │           ├── mapper/           # MyBatis Mappers
│   │   │   │           │   ├── DepartmentMapper.java
│   │   │   │           │   ├── PositionMapper.java
│   │   │   │           │   ├── EmployeeMapper.java
│   │   │   │           │   ├── ProbationMapper.java
│   │   │   │           │   ├── JobTransferMapper.java
│   │   │   │           │   └── ResignationMapper.java
│   │   │   │           ├── entity/           # Entity Classes
│   │   │   │           │   ├── Department.java
│   │   │   │           │   ├── Position.java
│   │   │   │           │   ├── Employee.java
│   │   │   │           │   ├── Probation.java
│   │   │   │           │   ├── JobTransfer.java
│   │   │   │           │   └── Resignation.java
│   │   │   │           ├── dto/              # Data Transfer Objects
│   │   │   │           │   ├── request/      # Request DTOs
│   │   │   │           │   └── response/     # Response DTOs
│   │   │   │           └── common/           # Common utilities
│   │   │   │               ├── Result.java   # Unified Response
│   │   │   │               └── PageResult.java
│   │   │   └── resources/
│   │   │       ├── mapper/                   # MyBatis XML Mappers
│   │   │       │   ├── DepartmentMapper.xml
│   │   │       │   ├── PositionMapper.xml
│   │   │       │   ├── EmployeeMapper.xml
│   │   │       │   ├── ProbationMapper.xml
│   │   │       │   ├── JobTransferMapper.xml
│   │   │       │   └── ResignationMapper.xml
│   │   │       ├── application.yml           # Application Configuration
│   │   │       └── application-dev.yml       # Development Profile
│   │   └── test/                             # Test files
│   └── pom.xml
│
├── frontend/                         # Vue 3 Frontend
│   ├── src/
│   │   ├── assets/                  # Static assets
│   │   ├── components/              # Reusable components
│   │   │   └── Layout.vue          # Main layout with sidebar
│   │   ├── views/                   # Page views
│   │   │   ├── department/         # Department management pages
│   │   │   ├── position/           # Position management pages
│   │   │   ├── employee/           # Employee management pages
│   │   │   ├── probation/          # Probation management pages
│   │   │   ├── job-transfer/       # Job transfer pages
│   │   │   ├── resignation/        # Resignation pages
│   │   │   └── report/             # Report pages
│   │   ├── stores/                 # Pinia stores
│   │   │   ├── department.js
│   │   │   ├── position.js
│   │   │   ├── employee.js
│   │   │   ├── probation.js
│   │   │   ├── jobTransfer.js
│   │   │   ├── resignation.js
│   │   │   └── report.js
│   │   ├── api/                    # API service layer
│   │   │   ├── request.js          # Axios instance
│   │   │   ├── department.js
│   │   │   ├── position.js
│   │   │   ├── employee.js
│   │   │   ├── probation.js
│   │   │   ├── jobTransfer.js
│   │   │   ├── resignation.js
│   │   │   └── report.js
│   │   ├── router/                 # Vue Router
│   │   │   └── index.js
│   │   ├── App.vue
│   │   └── main.js
│   ├── public/
│   ├── package.json
│   ├── vite.config.js
│   └── index.html
│
├── init.sql                         # Database initialization script
├── pom.xml                          # Maven configuration
└── README.md                        # This file
```

## Database Schema

The system uses 6 main tables:

1. **sys_department** - Department structure (hierarchical)
2. **sys_position** - Job/Position management
3. **sys_employee** - Core employee data
4. **sys_probation** - Probation tracking
5. **sys_job_transfer** - Job transfer history
6. **sys_resignation** - Resignation records

See `init.sql` for complete schema definition.

## Functional Modules

### Phase 1: Foundation
- ✅ Department Management (CRUD)
- ✅ Position Management (CRUD)

### Phase 2: Core Employee Lifecycle
- ✅ Employee Management (Add/Update)
- ✅ Probation Management
- ✅ Job Transfer Management (Record & Query)
- ✅ Resignation Management (Process & Query)

### Phase 3: Analytics
- ✅ New Employee Report
- ✅ Resigned Employee Report
- ✅ Job Transfer Report

## Setup Instructions

### Database Setup
1. Create MySQL database:
   ```sql
   CREATE DATABASE personmis CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

2. Run `init.sql` to create tables and initial data.

### Backend Setup
1. Configure database connection in `src/main/resources/application.yml`
2. Run `mvn clean install`
3. Start Spring Boot application

### Frontend Setup
1. Navigate to `frontend/` directory
2. Run `npm install`
3. Run `npm run dev`

## Next Steps

After reviewing the project structure and database schema, proceed with:
1. Backend Java implementation (Controllers, Services, Mappers)
2. Frontend Vue 3 implementation (Views, Components, API calls)

