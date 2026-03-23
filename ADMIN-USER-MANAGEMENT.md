# Admin & User Management System

## Overview
This document describes the admin panel and user management system with role-based access control.

## Features Implemented

### 1. User Roles
- **ADMIN**: Full access including user management
- **MANAGER**: Same as USER with potential for additional permissions
- **USER**: Can view and manage medicines, sales, and vaccinations

### 2. Admin Panel Features
- User listing with search and filters
- Create new users
- Edit existing users
- View user details
- Reset user passwords
- Enable/Disable users
- Delete users
- Role-based access control

### 3. Security Features
- Password encryption using BCrypt
- Role-based authorization
- Method-level security with `@PreAuthorize`
- Session management
- CSRF protection

## Default Users

The system creates three default users on first startup:

### Admin User
- **Username**: `admin`
- **Password**: `admin123`
- **Role**: ADMIN
- **Email**: admin@chemistshop.com
- **Phone**: +91-9876543210

### Manager User
- **Username**: `manager`
- **Password**: `manager123`
- **Role**: MANAGER
- **Email**: manager@chemistshop.com
- **Phone**: +91-9876543212

### Regular User
- **Username**: `user`
- **Password**: `user123`
- **Role**: USER
- **Email**: user@chemistshop.com
- **Phone**: +91-9876543211

## Access Control

### Admin Panel Access
- URL: `/admin/users`
- **Required Role**: ADMIN
- **Features**:
  - View all users
  - Create new users
  - Edit user details
  - Reset passwords
  - Enable/Disable users
  - Delete users

### Navigation Menu
- **Medicines**: All authenticated users
- **Sales**: All authenticated users
- **Vaccinations**: All authenticated users
- **Admin**: Only ADMIN role (menu item hidden for other roles)

## User Management Operations

### Creating a User
1. Navigate to Admin → Users
2. Click "Add New User"
3. Fill in required fields:
   - Username (required, unique)
   - Full Name (required)
   - Email (optional, unique if provided)
   - Phone (optional)
   - Password (required, min 6 characters)
   - Role (required: USER, MANAGER, or ADMIN)
   - Status (Active/Disabled)
4. Click "Create User"

### Editing a User
1. Navigate to Admin → Users
2. Click the edit icon (✏️) for the user
3. Update fields (username cannot be changed)
4. Leave password blank to keep current password
5. Click "Update User"

### Resetting Password
1. Navigate to Admin → Users
2. Click the key icon (🔑) for the user
3. Enter new password (min 6 characters)
4. Confirm password
5. Click "Reset Password"

### Enabling/Disabling Users
1. Navigate to Admin → Users
2. Click the toggle icon (🚫/✅) for the user
3. Confirm the action
4. User status will be updated

### Deleting Users
1. Navigate to Admin → Users
2. Click the delete icon (🗑️) for the user
3. Confirm deletion
4. **Note**: Cannot delete the last admin user

## Security Considerations

### Password Policy
- Minimum 6 characters
- Encrypted using BCrypt
- Never displayed in plain text

### Admin Protection
- Cannot disable the last active admin
- Cannot delete the last admin user
- Prevents system lockout

### Session Security
- Automatic logout on session expiration
- Secure cookie handling
- CSRF token validation

## API Endpoints

### Admin Endpoints (Require ADMIN role)
- `GET /admin/users` - List all users
- `GET /admin/users/new` - Show create user form
- `POST /admin/users` - Create new user
- `GET /admin/users/edit/{id}` - Show edit user form
- `POST /admin/users/{id}` - Update user
- `GET /admin/users/view/{id}` - View user details
- `POST /admin/users/delete/{id}` - Delete user
- `GET /admin/users/reset-password/{id}` - Show password reset form
- `POST /admin/users/reset-password/{id}` - Reset password
- `POST /admin/users/toggle-status/{id}` - Enable/Disable user

## Database Schema

### Users Table
```sql
CREATE TABLE users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(15),
    role VARCHAR(20) NOT NULL DEFAULT 'USER',
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    last_login TIMESTAMP,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);
```

## Role-Based View Restrictions

### Templates with Role-Based Navigation
All templates now include the Spring Security namespace and show the Admin menu only to users with ADMIN role:

```html
<a sec:authorize="hasRole('ADMIN')" th:href="@{/admin/users}" class="nav-link">Admin</a>
```

## Troubleshooting

### Cannot Access Admin Panel
- Ensure you're logged in as an admin user
- Check that your user has the ADMIN role
- Clear browser cache and cookies

### Password Reset Not Working
- Ensure new password is at least 6 characters
- Ensure passwords match
- Check for any validation errors

### Cannot Delete User
- Cannot delete the last admin user (system protection)
- Ensure you have ADMIN role
- Check if user exists

## Future Enhancements

Potential improvements:
1. Password strength requirements
2. Password expiry policy
3. Login attempt tracking
4. User activity logs
5. Email notifications for password resets
6. Two-factor authentication
7. Role-based permissions for specific features
8. User groups/departments
9. Bulk user operations
10. Export user list

## Support

For issues or questions:
1. Check application logs
2. Verify user roles and permissions
3. Ensure database is properly initialized
4. Contact system administrator