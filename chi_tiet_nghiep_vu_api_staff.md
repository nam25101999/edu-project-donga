# BÁO CÁO CHI TIẾT THIẾT KẾ NGHIỆP VỤ VÀ RESTFUL API
**Phân hệ: Quản lý Nhân sự & Giảng viên (Staff Module)**

---

## 1. THIẾT KẾ NGHIỆP VỤ (BUSINESS LOGIC DESIGN)

### 1.1. Luồng nghiệp vụ Tiếp nhận Nhân viên mới
Quy trình thêm mới một nhân viên trong hệ thống không chỉ đơn thuần là lưu vào bảng `employees` mà còn bao gồm các logic tự động hóa và kiểm tra ràng buộc.

**Sơ đồ luồng xử lý (Sequence Diagram):**
```mermaid
sequenceDiagram
    participant Admin
    participant Controller
    participant Service
    participant DB
    
    Admin->>Controller: POST /api/v1/employees (EmployeeRequest)
    Controller->>Service: create(request)
    
    Service->>DB: Kiểm tra employee_code đã tồn tại?
    alt Đã tồn tại
        DB-->>Service: Trả về trùng lặp
        Service-->>Admin: Throw 400 Bad Request
    else Chưa tồn tại
        Service->>DB: Kiểm tra User account
        alt Chưa có User
            Service->>Service: Tự động tạo User (username = employee_code)
            Service->>DB: Save User & Role (STAFF)
        end
        
        Service->>DB: Kiểm tra Chức vụ duy nhất (is_unique)
        loop Với mỗi PositionId trong request
            Service->>DB: Query bảng employee_positions xem có ai giữ vị trí is_unique chưa?
            alt Đã có người giữ (end_date is null)
                Service-->>Admin: Throw BusinessException (400)
            end
        end
        
        Service->>DB: Lưu Employee & Lịch sử chức vụ (EmployeePosition)
        DB-->>Service: Thành công
        Service-->>Admin: Trả về EmployeeResponse
    end
```

### 1.2. Quy tắc kiểm tra Chức vụ duy nhất (Uniqueness Constraint)
- **Định nghĩa:** Một số chức vụ như "Trưởng khoa", "Phó trưởng khoa phụ trách" được đánh dấu `is_unique = true` trong bảng `positions`.
- **Logic kiểm tra:** 
  - Hệ thống sử dụng câu lệnh `EXISTS` trong SQL để tìm kiếm các bản ghi trong `employee_positions` mà `position_id = :id` và `end_date IS NULL`.
  - Nếu tìm thấy, hệ thống ngăn chặn hành động gán chức vụ để đảm bảo mỗi đơn vị chỉ có duy nhất một người đứng đầu tại một thời điểm.

---

## 2. THIẾT KẾ RESTFUL API (API DESIGN)

### 2.1. Cấu trúc Response đồng nhất
Mọi kết quả trả về từ hệ thống đều được đóng gói trong một "vỏ bọc" (Envelope) `ApiResponse` để Frontend dễ dàng xử lý tập trung.

**Cấu trúc JSON mẫu:**
```json
{
  "status": 200,
  "message": "Success",
  "data": { ... },
  "timestamp": "2024-04-22T12:00:00",
  "meta": {
    "page": 0,
    "size": 10,
    "total": 100
  }
}
```

### 2.2. Đặc tả API Thêm mới Nhân viên (POST `/api/v1/employees`)

**Request Body (JSON):**
```json
{
  "employeeCode": "GV001",
  "fullName": "Nguyễn Văn A",
  "email": "vana@donga.edu.vn",
  "phone": "0905123456",
  "departmentId": "uuid-khoa-cntt",
  "positionIds": ["uuid-chuc-vu-giang-vien"],
  "academicDegree": "Thạc sĩ",
  "gender": "Nam",
  "dateOfBirth": "1990-01-01"
}
```

**Response thành công (200 OK):**
```json
{
  "status": 200,
  "message": "Success",
  "data": {
    "id": "uuid-nhan-vien-moi",
    "employeeCode": "GV001",
    "fullName": "Nguyễn Văn A",
    "department": {
      "id": "uuid-khoa-cntt",
      "name": "Khoa Công nghệ thông tin"
    },
    "positions": [
      {
        "id": "uuid-chuc-vu-giang-vien",
        "name": "Giảng viên"
      }
    ]
  },
  "timestamp": "2024-04-22T13:30:00"
}
```

### 2.3. Xử lý lỗi và HTTP Status Codes
Hệ thống sử dụng các mã lỗi tiêu chuẩn để chỉ thị trạng thái nghiệp vụ:
- `200 OK`: Truy vấn thành công.
- `201 Created`: Tạo mới thành công.
- `400 Bad Request`: Lỗi dữ liệu đầu vào hoặc vi phạm quy tắc nghiệp vụ (VD: Chức vụ đã có người đảm nhiệm).
- `401 Unauthorized`: Chưa đăng nhập hoặc Token hết hạn.
- `403 Forbidden`: Tài khoản không có quyền truy cập (VD: Sinh viên truy cập API Admin).
- `404 Not Found`: Không tìm thấy tài nguyên (VD: Mã nhân viên không tồn tại).
- `500 Internal Server Error`: Lỗi hệ thống chưa xác định.

---

## 3. CÁC ĐIỂM CẦN LƯU Ý KHI TRIỂN KHAI
1. **Transaction Management:** Tất cả các hành động liên quan đến nhiều bảng (như tạo Employee đồng thời tạo User) đều được bọc trong `@Transactional` để đảm bảo tính toàn vẹn dữ liệu (Atomic). Nếu tạo User thành công nhưng lưu Employee lỗi, hệ thống sẽ tự động Rollback.
2. **DTO Mapping:** Sử dụng MapStruct giúp chuyển đổi nhanh chóng giữa `RequestDTO` -> `Entity` và `Entity` -> `ResponseDTO`, loại bỏ logic thừa trong Controller.
