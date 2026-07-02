**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Assertions |
| --- | --- | --- |
| `AdminLoginServlet` | Handles admin login | `email` and `password` parameters are not null, `adminObj` is created and stored in session |
| `AdminLogoutServlet` | Handles admin logout | `adminObj` is removed from session, `successMsg` is set and redirect to `admin_login.jsp` |
| `Appointment` | Represents an appointment | `id`, `userId`, `fullName`, `gender`, `age`, `appointmentDate`, `email`, `phone`, `diseases`, `doctorId`, `address`, `status` are not null |

### Automated Test Plan

#### Integration/API Checks

| Test Case | Description |
| --- | --- |
| `AdminLoginServlet` integration test | Test `AdminLoginServlet` with valid and invalid credentials |
| `AdminLogoutServlet` integration test | Test `AdminLogoutServlet` with valid admin login |

#### Regression Suite

| Test Case | Description |
| --- | --- |
| `Appointment` validation test | Test `Appointment` constructor with valid and invalid data |
| `AdminLoginServlet` validation test | Test `AdminLoginServlet` with valid and invalid data |
| `AdminLogoutServlet` validation test | Test `AdminLogoutServlet` with valid and invalid data |

### Manual Test Cases

| Test Case | Steps | Expected Results |
| --- | --- | --- |
| Admin login | 1. Navigate to `admin_login.jsp` 2. Enter valid admin credentials 3. Click login button | Admin dashboard is displayed |
| Admin logout | 1. Navigate to `admin_login.jsp` 2. Enter valid admin credentials 3. Click login button 4. Click logout button | Admin dashboard is not displayed, `successMsg` is displayed |
| Invalid admin login | 1. Navigate to `admin_login.jsp` 2. Enter invalid admin credentials 3. Click login button | Error message is displayed |
| Invalid admin logout | 1. Navigate to `admin_login.jsp` 2. Enter valid admin credentials 3. Click login button 4. Click logout button (without login) | Error message is displayed |

### Version-Migration Focus

| Test Case | Description |
| --- | --- |
| Dependency version check | Check if all dependencies are compatible with Java 21 |
| Runtime version check | Check if the application runs correctly on Java 21 |
| Migration-specific tests | Test for any migration-specific issues, such as changes in API or database schema |