-- Seed Roles
-- Fix encoding for existing roles
UPDATE roles SET name = N'Quản trị viên', description = N'Toàn quyền hệ thống' WHERE code = 'ADMIN';
UPDATE roles SET name = N'Nhân viên', description = N'Quản lý đào tạo và hành chính' WHERE code = 'STAFF';
UPDATE roles SET name = N'Sinh viên', description = N'Người học trong hệ thống' WHERE code = 'STUDENT';
UPDATE roles SET name = N'Giảng viên', description = N'Giảng viên giảng dạy' WHERE code = 'LECTURER';

IF NOT EXISTS (SELECT 1 FROM roles WHERE code = 'ADMIN')
INSERT INTO roles (id, code, name, description, is_system, is_active, created_at) VALUES ('d1f1e1b1-aaaa-1111-8888-000000000001', 'ADMIN', N'Quản trị viên', N'Toàn quyền hệ thống', 1, 1, CURRENT_TIMESTAMP);

IF NOT EXISTS (SELECT 1 FROM roles WHERE code = 'STAFF')
INSERT INTO roles (id, code, name, description, is_system, is_active, created_at) VALUES ('d1f1e1b1-aaaa-1111-8888-000000000002', 'STAFF', N'Nhân viên', N'Quản lý đào tạo và hành chính', 1, 1, CURRENT_TIMESTAMP);

IF NOT EXISTS (SELECT 1 FROM roles WHERE code = 'STUDENT')
INSERT INTO roles (id, code, name, description, is_system, is_active, created_at) VALUES ('d1f1e1b1-aaaa-1111-8888-000000000003', 'STUDENT', N'Sinh viên', N'Người học trong hệ thống', 1, 1, CURRENT_TIMESTAMP);

IF NOT EXISTS (SELECT 1 FROM roles WHERE code = 'LECTURER')
INSERT INTO roles (id, code, name, description, is_system, is_active, created_at) VALUES ('d1f1e1b1-aaaa-1111-8888-000000000004', 'LECTURER', N'Giảng viên', N'Giảng viên giảng dạy', 1, 1, CURRENT_TIMESTAMP);

-- Seed Permissions
-- Module: Users
IF NOT EXISTS (SELECT 1 FROM permissions WHERE code = 'USER_VIEW')
INSERT INTO permissions (id, code, name, module, description, is_active, created_at) VALUES (NEWID(), 'USER_VIEW', N'Xem người dùng', N'Người dùng', N'Quyền xem danh sách và chi tiết người dùng', 1, CURRENT_TIMESTAMP);
IF NOT EXISTS (SELECT 1 FROM permissions WHERE code = 'USER_CREATE')
INSERT INTO permissions (id, code, name, module, description, is_active, created_at) VALUES (NEWID(), 'USER_CREATE', N'Thêm người dùng', N'Người dùng', N'Quyền tạo mới người dùng', 1, CURRENT_TIMESTAMP);
IF NOT EXISTS (SELECT 1 FROM permissions WHERE code = 'USER_UPDATE')
INSERT INTO permissions (id, code, name, module, description, is_active, created_at) VALUES (NEWID(), 'USER_UPDATE', N'Sửa người dùng', N'Người dùng', N'Quyền cập nhật người dùng', 1, CURRENT_TIMESTAMP);
IF NOT EXISTS (SELECT 1 FROM permissions WHERE code = 'USER_DELETE')
INSERT INTO permissions (id, code, name, module, description, is_active, created_at) VALUES (NEWID(), 'USER_DELETE', N'Xóa người dùng', N'Người dùng', N'Quyền xóa người dùng', 1, CURRENT_TIMESTAMP);

-- Module: Roles
IF NOT EXISTS (SELECT 1 FROM permissions WHERE code = 'ROLE_VIEW')
INSERT INTO permissions (id, code, name, module, description, is_active, created_at) VALUES (NEWID(), 'ROLE_VIEW', N'Xem vai trò', N'Vai trò', N'Quyền xem danh sách vai trò', 1, CURRENT_TIMESTAMP);
IF NOT EXISTS (SELECT 1 FROM permissions WHERE code = 'ROLE_CREATE')
INSERT INTO permissions (id, code, name, module, description, is_active, created_at) VALUES (NEWID(), 'ROLE_CREATE', N'Thêm vai trò', N'Vai trò', N'Quyền tạo mới vai trò', 1, CURRENT_TIMESTAMP);
IF NOT EXISTS (SELECT 1 FROM permissions WHERE code = 'ROLE_UPDATE')
INSERT INTO permissions (id, code, name, module, description, is_active, created_at) VALUES (NEWID(), 'ROLE_UPDATE', N'Sửa vai trò', N'Vai trò', N'Quyền cập nhật vai trò', 1, CURRENT_TIMESTAMP);
IF NOT EXISTS (SELECT 1 FROM permissions WHERE code = 'ROLE_DELETE')
INSERT INTO permissions (id, code, name, module, description, is_active, created_at) VALUES (NEWID(), 'ROLE_DELETE', N'Xóa vai trò', N'Vai trò', N'Quyền xóa vai trò', 1, CURRENT_TIMESTAMP);

-- Module: Departments
IF NOT EXISTS (SELECT 1 FROM permissions WHERE code = 'DEPT_VIEW')
INSERT INTO permissions (id, code, name, module, description, is_active, created_at) VALUES (NEWID(), 'DEPT_VIEW', N'Xem khoa', N'Khoa', N'Quyền xem danh sách khoa', 1, CURRENT_TIMESTAMP);
IF NOT EXISTS (SELECT 1 FROM permissions WHERE code = 'DEPT_CREATE')
INSERT INTO permissions (id, code, name, module, description, is_active, created_at) VALUES (NEWID(), 'DEPT_CREATE', N'Thêm khoa', N'Khoa', N'Quyền tạo mới khoa', 1, CURRENT_TIMESTAMP);
IF NOT EXISTS (SELECT 1 FROM permissions WHERE code = 'DEPT_UPDATE')
INSERT INTO permissions (id, code, name, module, description, is_active, created_at) VALUES (NEWID(), 'DEPT_UPDATE', N'Sửa khoa', N'Khoa', N'Quyền cập nhật khoa', 1, CURRENT_TIMESTAMP);
IF NOT EXISTS (SELECT 1 FROM permissions WHERE code = 'DEPT_DELETE')
INSERT INTO permissions (id, code, name, module, description, is_active, created_at) VALUES (NEWID(), 'DEPT_DELETE', N'Xóa khoa', N'Khoa', N'Quyền xóa khoa', 1, CURRENT_TIMESTAMP);

-- Module: Academic
IF NOT EXISTS (SELECT 1 FROM permissions WHERE code = 'ACAD_VIEW')
INSERT INTO permissions (id, code, name, module, description, is_active, created_at) VALUES (NEWID(), 'ACAD_VIEW', N'Xem học thuật', N'Học thuật', N'Quyền xem dữ liệu học thuật', 1, CURRENT_TIMESTAMP);
IF NOT EXISTS (SELECT 1 FROM permissions WHERE code = 'ACAD_MANAGE')
INSERT INTO permissions (id, code, name, module, description, is_active, created_at) VALUES (NEWID(), 'ACAD_MANAGE', N'Quản lý học thuật', N'Học thuật', N'Quyền quản lý chương trình, môn học', 1, CURRENT_TIMESTAMP);

-- Module: News & Comments
IF NOT EXISTS (SELECT 1 FROM permissions WHERE code = 'NEWS_VIEW')
INSERT INTO permissions (id, code, name, module, description, is_active, created_at) VALUES (NEWID(), 'NEWS_VIEW', N'Xem tin tức', N'Tin tức', N'Quyền xem danh sách tin tức nội bộ', 1, CURRENT_TIMESTAMP);
IF NOT EXISTS (SELECT 1 FROM permissions WHERE code = 'NEWS_MANAGE')
INSERT INTO permissions (id, code, name, module, description, is_active, created_at) VALUES (NEWID(), 'NEWS_MANAGE', N'Quản lý tin tức', N'Tin tức', N'Quyền đăng và duyệt tin tức', 1, CURRENT_TIMESTAMP);
IF NOT EXISTS (SELECT 1 FROM permissions WHERE code = 'COMMENT_POST')
INSERT INTO permissions (id, code, name, module, description, is_active, created_at) VALUES (NEWID(), 'COMMENT_POST', N'Bình luận', N'Tin tức', N'Quyền bình luận bài viết', 1, CURRENT_TIMESTAMP);
IF NOT EXISTS (SELECT 1 FROM permissions WHERE code = 'COMMENT_MANAGE')
INSERT INTO permissions (id, code, name, module, description, is_active, created_at) VALUES (NEWID(), 'COMMENT_MANAGE', N'Quản lý bình luận', N'Tin tức', N'Quyền xóa và ẩn bình luận', 1, CURRENT_TIMESTAMP);

-- Link permissions to ADMIN role
INSERT INTO role_permissions (role_id, permission_id)
SELECT 'd1f1e1b1-aaaa-1111-8888-000000000001', id FROM permissions
WHERE id NOT IN (SELECT permission_id FROM role_permissions WHERE role_id = 'd1f1e1b1-aaaa-1111-8888-000000000001');

-- Seed Admin User (password: admin123)
IF NOT EXISTS (SELECT 1 FROM users WHERE username = 'admin')
INSERT INTO users (id, username, password, full_name, email, is_active, created_at)
VALUES ('a1e1e1b1-aaaa-1111-8888-000000000001', 'admin', '$2a$10$1OAFmhof4PsLa2dsJNE.zO0kBb6u.2ZT7zt2pdkaH7MonZq3squIq', N'Hệ thống Admin', 'admin@donga.edu.vn', 1, CURRENT_TIMESTAMP);

-- Link Admin User to ADMIN Role
IF NOT EXISTS (SELECT 1 FROM user_roles WHERE user_id = 'a1e1e1b1-aaaa-1111-8888-000000000001' AND role_id = 'd1f1e1b1-aaaa-1111-8888-000000000001')
INSERT INTO user_roles (user_id, role_id) VALUES ('a1e1e1b1-aaaa-1111-8888-000000000001', 'd1f1e1b1-aaaa-1111-8888-000000000001');

-- Seed Sample Academic Data for Testing
-- Fix encoding for existing academic data
UPDATE departments SET name = N'Khoa Kỹ thuật', location = N'Tòa nhà A' WHERE code = 'K-KT';
UPDATE majors SET name = N'Công nghệ Kỹ thuật Cơ khí' WHERE code = 'M-CK';
UPDATE training_programs SET name = N'Chương trình đào tạo Cơ khí 2024', degree = N'Kỹ sư' WHERE code = 'TP-CK-2024';

-- 1. Department (Kỹ thuật)
IF NOT EXISTS (SELECT 1 FROM departments WHERE code = 'K-KT')
INSERT INTO departments (id, code, name, location, email, is_active, created_at)
VALUES ('bd3f0e69-acb4-5a07-96c4-1da879b6128b', 'K-KT', N'Khoa Kỹ thuật', N'Tòa nhà A', 'technical@donga.edu.vn', 1, CURRENT_TIMESTAMP);

-- 2. Major (Cơ khí)
IF NOT EXISTS (SELECT 1 FROM majors WHERE code = 'M-CK')
INSERT INTO majors (id, code, name, department_id, is_active, created_at)
VALUES ('daaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee', 'M-CK', N'Công nghệ Kỹ thuật Cơ khí', (SELECT id FROM departments WHERE code = 'K-KT'), 1, CURRENT_TIMESTAMP);

-- 3. Training Program (Linked to Major Cơ khí)
IF NOT EXISTS (SELECT 1 FROM training_programs WHERE code = 'TP-CK-2024')
INSERT INTO training_programs (id, code, name, major_id, degree, total_credits, duration_years, is_active, created_at)
VALUES ('dbbbbbbb-cccc-dddd-eeee-ffffffffffff', 'TP-CK-2024', N'Chương trình đào tạo Cơ khí 2024', (SELECT id FROM majors WHERE code = 'M-CK'), N'Kỹ sư', 150, 4.5, 1, CURRENT_TIMESTAMP);

-- 4. Sample News Tags
-- Fix encoding for news tags
UPDATE news_tags SET name = N'Thông báo', description = N'Thông báo từ nhà trường' WHERE code = 'THONG-BAO';
UPDATE news_tags SET name = N'Sự kiện', description = N'Các sự kiện sắp diễn ra' WHERE code = 'SU-KIEN';
UPDATE news_tags SET name = N'Học thuật', description = N'Tin tức về đào tạo và học thuật' WHERE code = 'HOC-THUAT';

IF NOT EXISTS (SELECT 1 FROM news_tags WHERE code = 'THONG-BAO')
INSERT INTO news_tags (id, code, name, description, is_active, created_at)
VALUES (NEWID(), 'THONG-BAO', N'Thông báo', N'Thông báo từ nhà trường', 1, CURRENT_TIMESTAMP);
IF NOT EXISTS (SELECT 1 FROM news_tags WHERE code = 'SU-KIEN')
INSERT INTO news_tags (id, code, name, description, is_active, created_at)
VALUES (NEWID(), 'SU-KIEN', N'Sự kiện', N'Các sự kiện sắp diễn ra', 1, CURRENT_TIMESTAMP);
IF NOT EXISTS (SELECT 1 FROM news_tags WHERE code = 'HOC-THUAT')
INSERT INTO news_tags (id, code, name, description, is_active, created_at)
VALUES (NEWID(), 'HOC-THUAT', N'Học thuật', N'Tin tức về đào tạo và học thuật', 1, CURRENT_TIMESTAMP);
