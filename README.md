# Campus Equipment Lending

## Project Overview

Campus Equipment Lending is a backend REST API for managing campus equipment lending desks and equipment listings. This application allows university departments to manage lending desks and track equipment inventory through a structured API.

## Project Objectives

- Provide a RESTful API for managing lending desk profiles
- Enable equipment item management with category tagging
- Support searching profiles and listings by category tags
- Implement proper JPA relationships between lending desks and equipment
- Ensure data persistence with MySQL database
- Follow Spring Boot best practices with proper layering

## Technology Stack

- **Framework**: Spring Boot 3.3.0
- **Build Tool**: Maven
- **Programming Language**: Java 17
- **Database**: MySQL 8.0
- **Persistence**: Spring Data JPA with Hibernate
- **Validation**: Jakarta Bean Validation
- **Utilities**: Lombok

## Spring Initializr Configuration

- **Project**: Maven
- **Language**: Java
- **Spring Boot**: 3.3.0
- **Group**: edu.sst
- **Artifact**: campus-equipment-lending
- **Name**: Campus Equipment Lending
- **Description**: Backend REST API for campus lending desks and equipment listings.
- **Package Name**: edu.sst.campusequipmentlending
- **Packaging**: Jar
- **Java Version**: 17
- **Dependencies**:
  - Spring Web
  - Spring Data JPA
  - MySQL Driver
  - Validation
  - Lombok

## Prerequisites

- Java 17 or later installed
- Maven 3.6.0 or later
- MySQL 8.0 or later running
- MySQL Workbench or MySQL command line access

## Project Package Structure

```
src/main/java/edu/sst/campusequipmentlending/
├── CampusEquipmentLendingApplication.java  (Main Spring Boot application)
├── controller/
│   ├── EquipmentItemController.java
│   └── LendingDeskProfileController.java
├── service/
│   ├── EquipmentItemService.java
│   └── LendingDeskProfileService.java
├── repository/
│   ├── EquipmentItemRepository.java
│   └── LendingDeskProfileRepository.java
├── entity/
│   ├── EquipmentItem.java
│   └── LendingDeskProfile.java
├── dto/
│   ├── EquipmentItemCreateRequest.java
│   ├── EquipmentItemReplaceRequest.java
│   ├── EquipmentItemPatchRequest.java
│   ├── EquipmentItemResponse.java
│   ├── LendingDeskProfileCreateRequest.java
│   ├── LendingDeskProfileReplaceRequest.java
│   ├── LendingDeskProfilePatchRequest.java
│   └── LendingDeskProfileResponse.java
├── exception/
│   ├── DuplicateEmailException.java
│   ├── InvalidRequestException.java
│   └── ResourceNotFoundException.java
└── resources/
    └── application.properties
```

## Database Creation Instructions

1. Start MySQL server
2. Create the database:
   ```sql
   CREATE DATABASE campus_equipment_lending;
   CREATE USER IF NOT EXISTS 'campus_user'@'localhost' IDENTIFIED BY 'campus_password';
   GRANT ALL PRIVILEGES ON campus_equipment_lending.* TO 'campus_user'@'localhost';
   FLUSH PRIVILEGES;
   ```
3. Configure database credentials in `src/main/resources/application.properties` using environment variables:
   - `DB_URL`: JDBC URL (default: `jdbc:mysql://localhost:3306/campus_equipment_lending?useSSL=false&serverTimezone=UTC`)
   - `DB_USERNAME`: Database username (default: `root`)
   - `DB_PASSWORD`: Database password
   - `DB_DRIVER`: Driver class name (default: `com.mysql.cj.jdbc.Driver`)

## MySQL Configuration

The application connects to MySQL using the following configuration:

- **Database URL**: `jdbc:mysql://localhost:3306/campus_equipment_lending?useSSL=false&serverTimezone=UTC`
- **Username**: `root` (or configurable via `DB_USERNAME` environment variable)
- **Password**: Configurable via `DB_PASSWORD` environment variable
- **Driver**: `com.mysql.cj.jdbc.Driver`
- **Hibernate Dialect**: `org.hibernate.dialect.MySQL8Dialect`
- **DDL Auto**: `update` (creates tables automatically, preserves existing data on restart)

The `application.properties` uses environment variable defaults so that real credentials are not hardcoded. Set actual values via environment variables or a local configuration file (e.g., `application-local.properties` which is gitignored).

## How to Run the Project

1. **Using Maven**:
   ```bash
   ./mvnw clean compile
   ./mvnw spring-boot:run
   ```

2. **Using environment variables** (for MySQL connection):
   ```bash
   export DB_PASSWORD=your_password
   ./mvnw spring-boot:run
   ```

3. **The application will start on**: `http://localhost:8080`

## API Endpoint Documentation

### Lending Desk Profile Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/profiles` | Create a new lending desk profile |
| GET | `/api/profiles` | Retrieve all lending desk profiles |
| GET | `/api/profiles/{id}` | Retrieve a lending desk profile by ID |
| PUT | `/api/profiles/{id}` | Replace a lending desk profile completely |
| PATCH | `/api/profiles/{id}` | Partially update a lending desk profile |
| GET | `/api/profiles/search?tag=media` | Search profiles by tag |

### Equipment Item Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/listings` | Create a new equipment listing |
| GET | `/api/listings` | Retrieve all equipment listings |
| GET | `/api/listings/{id}` | Retrieve an equipment listing by ID |
| PUT | `/api/listings/{id}` | Replace an equipment listing completely |
| PATCH | `/api/listings/{id}` | Partially update an equipment listing |
| GET | `/api/listings/search?tag=camera` | Search listings by tag |
| GET | `/api/listings/by-owner/{ownerId}` | Retrieve listings by owner ID |

### Request/Response DTOs

#### LendingDeskProfileCreateRequest
```json
{
  "deskName": "Media Lab Lending Desk",
  "email": "media-desk@example.test",
  "equipmentSummary": "Camera and audio equipment",
  "supportedCategories": ["media"]
}
```

#### LendingDeskProfileResponse
```json
{
  "id": 1,
  "deskName": "Media Lab Lending Desk",
  "email": "media-desk@example.test",
  "equipmentSummary": "Camera and audio equipment",
  "supportedCategories": ["media"]
}
```

#### EquipmentItemCreateRequest
```json
{
  "assetName": "Camera CAM-014",
  "description": "Mirrorless camera kit with battery and bag",
  "categories": ["camera"],
  "ownerId": 1
}
```

#### EquipmentItemResponse
```json
{
  "id": 1,
  "assetName": "Camera CAM-014",
  "description": "Mirrorless camera kit with battery and bag",
  "categories": ["camera"],
  "ownerId": 1,
  "ownerDeskName": "Media Lab Lending Desk"
}
```

## HTTP Response Codes

| Scenario | Status Code |
|----------|-------------|
| Successful create | 201 Created |
| Successful read | 200 OK |
| Successful update | 200 OK |
| Empty list | 200 OK |
| Empty search results | 200 OK |
| Invalid request | 400 Bad Request |
| Missing profile | 404 Not Found |
| Missing listing | 404 Not Found |
| Missing owner | 404 Not Found |
| Duplicate contact email | 409 Conflict |

## PATCH Implementation and Null Handling

PATCH requests modify only the fields supplied by the client:

- **Omitted field**: Keeps the existing value
- **Explicit null for a required field**: Returns HTTP 400
- **Explicit null for an optional field**: Allowed if designed to be nullable
- **Invalid values**: Returns HTTP 400

Example PATCH request:
```json
PATCH /api/listings/1
{
  "assetName": "Camera CAM-015"
}
```

Expected response (other fields unchanged):
```json
{
  "id": 1,
  "assetName": "Camera CAM-015",
  "description": "Mirrorless camera kit with battery and bag",
  "categories": ["camera"],
  "ownerId": 1
}
```

## Postman Testing Instructions

Test all required endpoints using Postman:

### Profile Tests
1. **Create profile**: POST `/api/profiles` with valid JSON
2. **Find all profiles**: GET `/api/profiles`
3. **Find profile by ID**: GET `/api/profiles/1`
4. **Replace profile using PUT**: PUT `/api/profiles/1` with complete DTO
5. **Patch profile using PATCH**: PATCH `/api/profiles/1` with partial DTO
6. **Search profile by tag**: GET `/api/profiles/search?tag=media`

### Equipment Tests
1. **Create equipment listing**: POST `/api/listings` with valid JSON
2. **Find all listings**: GET `/api/listings`
3. **Find listing by ID**: GET `/api/listings/1`
4. **Replace listing using PUT**: PUT `/api/listings/1` with complete DTO
5. **Patch listing using PATCH**: PATCH `/api/listings/1` with partial DTO
6. **Search listing by tag**: GET `/api/listings/search?tag=camera`
7. **Find listings by owner ID**: GET `/api/listings/by-owner/1`

### Error and Edge-Case Tests
1. Search with uppercase `MEDIA`
2. Search with uppercase `CAMERA`
3. Search for a nonexistent tag
4. Retrieve a nonexistent profile (expect 404)
5. Retrieve a nonexistent listing (expect 404)
6. Create a listing using an invalid owner ID (expect 404)
7. Find listings using an unknown owner ID (expect empty list or 404)
8. Create duplicate email profiles (expect 409)
9. Update an email to an email already used by another profile (expect 409)
10. Submit an empty desk name (expect 400)
11. Submit an invalid email address (expect 400)
12. Submit an empty asset name (expect 400)
13. Submit a missing description (expect 400)
14. PATCH only the asset name
15. Verify all other equipment fields remain unchanged
16. PATCH a required field with explicit null (expect 400)
17. Verify HTTP 400 for invalid input

## JPA Relationship Explanation

The application implements a bidirectional many-to-one/one-to-many relationship:

- **LendingDeskProfile** has a `@OneToMany` relationship with `EquipmentItem` (mappedBy = "owner")
- **EquipmentItem** has a `@ManyToOne` relationship with `LendingDeskProfile` (via `@JoinColumn(name = "owner_id")`)

This means:
- Each lending desk can manage multiple equipment items
- Each equipment item belongs to one lending desk
- The foreign key `owner_id` is stored in the `equipment_items` table
- Categories are stored as `@ElementCollection` in separate tables
- Cascade settings: `CascadeType.ALL` on the owner side, but `orphanRemoval = false` to prevent unintended deletion

## Git Setup Instructions

1. Initialize Git repository: `git init`
2. Add all files: `git add -A`
3. Create commits after development stages:
   - `git commit -m "chore: initialize Spring Boot project with Maven"`
   - `git commit -m "chore: configure MySQL database and JPA"`
   - `git commit -m "feat: add lending desk and equipment entities"`
   - And so on (see suggested commit sequence in assignment)
4. Add .gitignore to exclude:
   - `target/`, `.idea/`, `.vscode/`, `*.iml`, `.classpath`, `.project`, `.settings/`, `.DS_Store`, `.env`, `application-local.properties`
5. Never commit database passwords or private credentials

## Project Verification Checklist

- [ ] Project initialized through Spring Initializr
- [ ] Required Spring Boot base package: `edu.sst.campusequipmentlending`
- [ ] Connects to MySQL database
- [ ] Both entity classes persisted through JPA
- [ ] One-to-many and many-to-one relationship works
- [ ] Both repositories extend JpaRepository
- [ ] Custom tag searches work correctly
- [ ] All eight DTO classes exist
- [ ] Both service classes contain every required method
- [ ] Both controllers expose every required endpoint
- [ ] HTTP status codes follow the assignment
- [ ] PUT replaces the complete editable state
- [ ] PATCH changes only supplied fields
- [ ] Explicit null handling is documented and tested
- [ ] Duplicate email conflicts are handled
- [ ] Missing resources and owners return 404
- [ ] Search results with no matches return empty arrays
- [ ] Records survive an application restart
- [ ] All required APIs have been tested
- [ ] README.md is complete
- [ ] Git contains genuine, meaningful development commits
- [ ] Working tree is clean
- [ ] Actual full Git commit hash is available for submission