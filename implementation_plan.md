# Edu Project - Spring Boot Backend Implementation Plan

## Goal Description

The objective is to build a production-ready backend system based on the 47 database tables defined in the provided Excel file (`Phân tích các bảng dữ liệu_ReviewFinal_ok.xlsx`). The backend will be implemented using **Java Spring Boot** and **SQL Server**.

## 1. Database Analysis

The schema contains 47 tables, logically divided into several core domains:

1. **User Management & RBAC (Nhóm I)**: `users`, `roles`, `user_roles`, `permissions`, `role_permissions`.
2. **Student Management (Nhóm II)**: `students`, `student_classes`, `student_classe_sections`, `advisor_classe_sections`, `student_status`.
3. **Staff & Departments (Nhóm III)**: `departments`, `positions`, `employees`, `employee_positions`.
4. **Programs & Courses (Nhóm IV)**: `majors`, `training_programs`, `courses`, `training_program_courses`.
5. **Class & Registration (Nhóm V & VI)**: `academic_years`, `school_years`, `semesters`, `course_sections`, `student_course_sections`, `registration_periods`, `course_registrations`, `equivalent_courses`.
6. **Infrastructure & Scheduling (Nhóm VII)**: `buildings`, `floors`, `rooms`, `schedules`, `time_slots`.
7. **Grading (Nhóm VIII)**: `grade_components`, `student_component_grades`, `student_summaries`, `grade_scales`.
8. **Tuition & Payments (Nhóm IX)**: `tuition_fees`, `student_tuition`, `payments`.
9. **Exams**: `exam_types`, `exams`, `exam_rooms`, `exam_registrations`, `exam_results`, `exam_papers`.
10. **System & Notifications**: `notifications`, `user_notifications`, `logs`, `settings`.
11. **Email Service**: `email_templates`, `email_attachments`, `email_groups`, `email_queue`, `smtp_configs`, `email_logs`.

> [!TIP]
> The database has a consistent pattern where almost all tables contain audit fields: `created_at`, `updated_at`, `created_by`, `updated_by`, `deleted_at`, `deleted_by`, and `is_active`. We can use Spring Data JPA `@MappedSuperclass` for these fields to avoid boilerplate. Also, `deleted_at` implies **Soft Delete** logic.

## 2. ERD (Macro Level)

```mermaid
erDiagram
    USERS ||--o{ EMPLOYEES : "has"
    USERS ||--o{ STUDENTS : "has"
    USERS ||--o{ USER_ROLES : "belongs_to"
    ROLES ||--o{ USER_ROLES : "assigned_to"

    DEPARTMENTS ||--o{ EMPLOYEES : "manages"
    DEPARTMENTS ||--o{ MAJORS : "offers"
    
    MAJORS ||--o{ TRAINING_PROGRAMS : "has"
    TRAINING_PROGRAMS ||--o{ TRAINING_PROGRAM_COURSES : "contains"
    COURSES ||--o{ TRAINING_PROGRAM_COURSES : "included_in"

    COURSES ||--o{ COURSE_SECTIONS : "has_class"
    STUDENTS ||--o{ STUDENT_COURSE_SECTIONS : "enrolls_in"
    COURSE_SECTIONS ||--o{ STUDENT_COURSE_SECTIONS : "has_students"
    
    STUDENT_COURSE_SECTIONS ||--o{ STUDENT_COMPONENT_GRADES : "has_grades"
    STUDENT_COURSE_SECTIONS ||--o{ STUDENT_SUMMARIES : "has_summary"
```

## 3. SQL Script Strategy

A complete ANSI SQL Server script will be generated mapping `UNIQUEIDENTIFIER` to `NEWID()` as default, implementing foreign keys, standard constraints (`NOT NULL`), and soft-delete indices. Due to its size (~1500+ lines), it will be exported directly as `schema.sql`.

## 4. Backend Architecture

**Tech Stack**: Java 21, Spring Boot 3.2.x, Spring Data JPA, SQL Server, Spring Security (JWT), MapStruct (DTO mapping).

**Clean Architecture Structure**:
- `com.edusys.core`: Common utilities, Base Entities (`AuditableEntity`), Global Exception Handlers.
- `com.edusys.security`: JWT Filter, RBAC logic.
- `com.edusys.modules.*`: Feature-sliced packages.
  - `.users`: Users, Roles, Permissions
  - `.students`: Student demographics and status
  - `.academic`: Programs, Courses, Grades
  - `.finance`: Tuition, Payments
  - `.system`: Emails, Logs, Settings

**Layers within each module**:
- `model/entity`: JPA Entities representing tables.
- `repository`: Spring Data JPA Interfaces.
- `dto`: Request/Response objects.
- `mapper`: MapStruct interfaces for Entity <-> DTO conversion.
- `service`: Business logic interfaces and implementations.
- `controller`: REST APIs endpoints.

## 5. API Design

RESTful APIs with standard conventions:
- `GET /api/v1/{resource}` - Paginated & Filtered list.
- `GET /api/v1/{resource}/{id}` - Get details.
- `POST /api/v1/{resource}` - Create.
- `PUT /api/v1/{resource}/{id}` - Update.
- `DELETE /api/v1/{resource}/{id}` - Soft Delete.

*Example - Course Sections:*
- `GET /api/v1/course-sections?semesterId=xyz&status=open`
- Response wrapper format:
```json
{
  "code": 200,
  "message": "Success",
  "data": { ... },
  "meta": { "page": 1, "size": 20, "total": 100 }
}
```

## Security Design

1. **Authentication**: Form-based login generating a short-lived `JWT` Access Token and a long-lived Refresh Token.
2. **Authorization**: RBAC mechanism intercepting requests via `@PreAuthorize("hasAuthority('ROLE_ADMIN')")` or custom permission checking based on `role_permissions` and `permissions` tables.
3. **Audit Trails**: Security Context will feed `create_by` and `updated_by` through Spring Data `@EnableJpaAuditing` and `AuditorAware`.

## User Review Required

> [!IMPORTANT]
> The database schema has **47 tables**. Scaffolding Controller, Service, Repository, DTO, and Entities for all 47 tables will yield hundreds of files. 
> **Question**: Should I fully generate the structure for **all 47 tables**, or do you want me to start with the **Core Modules** (Users, Roles, Students, Courses, Registration) to ensure high-quality code, then you can follow the patterns for the rest?

## Verification Plan

- [ ] Execute `schema.sql` against a local/test SQL Server to verify constraints and relationships.
- [ ] Ensure Spring Boot context loads successfully without JPA mapping errors.
- [ ] Verify BaseEntity inheritance for Audit fields works over a simple CRUD operation.
