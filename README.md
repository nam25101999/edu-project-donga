# EduSys - Hệ thống Quản lý Đào tạo & Nhân sự (ERP University)

EduSys là một hệ thống quản lý tổng thể dành cho các cơ sở giáo dục đại học, được xây dựng theo kiến trúc Modular Monolith hiện đại, tập trung vào tính bảo mật, hiệu năng và trải nghiệm người dùng cao cấp.

## 🚀 Tính năng chính

### 1. Quản lý Nhân sự (Staff Module)
- Quản lý hồ sơ nhân viên, giảng viên.
- Theo dõi quá trình công tác, chức vụ theo khoa/phòng ban.
- Cơ chế ràng buộc chức vụ độc nhất (is_unique) cho các vị trí lãnh đạo.

### 2. Quản lý Đào tạo (Academic Module)
- Quản lý danh mục Khoa, Ngành học.
- Quản lý Chương trình đào tạo và Môn học.
- Theo dõi tiến độ và cấu trúc tín chỉ.

### 3. Quản lý Người dùng & Phân quyền (Security Module)
- Xác thực dựa trên JWT (JSON Web Token).
- Hệ thống phân quyền chi tiết đến từng hành động (RBAC - Role Based Access Control).
- Quản lý vai trò (Admin, Staff, Student, Lecturer) linh hoạt.

### 4. Tin tức & Thông báo (News Module)
- Hệ thống đăng tin nội bộ, sự kiện và học thuật.
- Phân loại theo thẻ (Tags) và trạng thái (Draft, Published).

### 5. Cơ sở vật chất (Infrastructure)
- Quản lý sơ đồ Tòa nhà, Tầng và Phòng học/Phòng chức năng.

### 6. Hệ thống & Nhật ký (System Logs)
- Ghi vết mọi hoạt động Thêm/Sửa/Xóa thông qua AOP Logging.
- Theo dõi lịch sử tác động dữ liệu.

## 🛠 Công nghệ sử dụng

### Backend (Spring Boot)
- **Framework:** Spring Boot 3.2.4
- **Database:** Microsoft SQL Server
- **ORM:** Spring Data JPA (Hibernate)
- **Security:** Spring Security & JWT
- **Lombok:** Giảm thiểu boilerplate code
- **AOP:** Xử lý logging và security cross-cutting concerns

### Frontend (React)
- **Library:** React 18 (Vite)
- **Styling:** Tailwind CSS (Modern Glassmorphism Design)
- **Animation:** Framer Motion
- **State Management:** Zustand
- **Querying:** TanStack Query (React Query)
- **Icons:** Lucide React
- **Localization:** i18next (Hỗ trợ đa ngôn ngữ Vi/En)

## 📦 Hướng dẫn cài đặt

### Yêu cầu hệ thống
- JDK 17+
- Node.js 18+
- SQL Server 2019+

### Cấu hình Backend
1. Tạo cơ sở dữ liệu `EduDb` trong SQL Server.
2. Cập nhật thông tin kết nối trong `backend/src/main/resources/application.yml`.
3. Chạy lệnh:
```bash
cd backend
./mvnw spring-boot:run
```

### Cấu hình Frontend
1. Cài đặt dependencies:
```bash
cd frontend
npm install
```
2. Chạy môi trường phát triển:
```bash
npm run dev
```

## 📝 Quy ước dự án
- **Commit Message:** Tuân thủ chuẩn Conventional Commits (feat, fix, docs, refactor, ...).
- **Encoding:** Toàn bộ hệ thống sử dụng UTF-8.
- **API:** Tuân thủ chuẩn RESTful API v1.

---
© 2026 EduSys Team - Hệ thống được phát triển chuyên nghiệp cho đồ án CNTT.
