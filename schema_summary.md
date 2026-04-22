# Database Schema Summary

Total Tables: 47

## users
- `id` (UNIQUEIDENTIFIER): Khóa chính của người dùng
- `username` (NVARCHAR(100)): Tên đăng nhập (duy nhất)
- `password` (NVARCHAR(255)): Mật khẩu đã được mã hóa
- `full_name` (NVARCHAR(100)): Họ và tên người dùng
- `email` (NVARCHAR(100)): Email người dùng
- `phone` (NVARCHAR(20)): Số điện thoại
- `avatar_url` (NVARCHAR(255)): Ảnh đại diện
- `last_login_at` (DATETIME2): Thời điểm đăng nhập gần nhất
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa (xóa mềm)
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực (1: hoạt động, 0: khóa)

## roles
- `id` (UNIQUEIDENTIFIER): Khóa chính của vai trò
- `code` (NVARCHAR(100)): Mã vai trò (ADMIN, GIAOVU, …)
- `name` (NVARCHAR(255)): Tên vai trò hiển thị
- `description` (NVARCHAR(255)): Mô tả chức năng vai trò
- `is_system` (BIT): Vai trò hệ thống (không xóa)
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa (xóa mềm)
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực

## role_permissions
- `id` (UNIQUEIDENTIFIER): Khóa chính
- `role_id` (UNIQUEIDENTIFIER): FK → roles.id
- `permission_id` (UNIQUEIDENTIFIER): FK → permissions.id
- `created_at` (DATETIME2): Thời điểm gán quyền
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người thực hiện gán
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm thu hồi quyền (xóa mềm)
- `deleted_by` (UNIQUEIDENTIFIER): Người thu hồi quyền
- `is_active` (BIT): Trạng thái hiệu lực

## permissions
- `id` (UNIQUEIDENTIFIER): Khóa chính của quyền
- `code` (NVARCHAR(100)): Mã quyền (duy nhất, dùng trong code)
- `name` (NVARCHAR(255)): Tên quyền hiển thị
- `module` (NVARCHAR(100)): Nhóm chức năng (STUDENT, COURSE, GRADE, …)
- `description` (NVARCHAR(255)): Mô tả quyền
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa (xóa mềm)
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực

## user_roles
- `id` (UNIQUEIDENTIFIER): Khóa chính
- `user_id` (UNIQUEIDENTIFIER): FK → users.id
- `role_id` (UNIQUEIDENTIFIER): FK →  roles.id
- `created_at` (DATETIME2): Thời điểm gán vai trò
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người thực hiện gán
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm hủy gán (xóa mềm)
- `deleted_by` (UNIQUEIDENTIFIER): Người hủy gán
- `is_active` (BIT): Trạng thái hiệu lực
- `students` (Thông tin hồ sơ sinh viên): 
- `student_classes` (Lớp hành chính/Lớp sinh hoạt: lưu Tên các lớp học hành chính, lớp sinh hoạt): 
- `student_classe_sections` (Quản lý danh sách sinh viên trong lớp học hành chính): 
- `advisor_classe_sections` (Danh sách giảng viên (CVHT) phụ trách lớp Hành chính): 
- `student_status` (Bảng lịch sử trạng thái sinh viên (đang học, bảo lưu, thôi học, tốt nghiệp)): 
- `id` (UNIQUEIDENTIFIER): Khóa chính
- `user_id` (UNIQUEIDENTIFIER): FK → users.id
- `code` (VARCHAR(100)): Mã số sinh viên (Duy nhất)
- `full_name` (NVARCHAR(255)): Họ và tên sinh viên
- `date_of_birth` (DATE): ngày sinh của sinh viên
- `gender` (NVARCHAR(10),): 1: Nam, 2: Nữ, 0: Khác
- `personal_identification_number` (VARCHAR(20)): CMND/CCCD
- `date_of_issue` (DATE): Ngày cấp CMND/CCCD
- `card_place` (NVARCHAR(100)): Nơi cấp CCCD
- `address` (NVARCHAR(300)): địa chỉ thường trú
- `current_address` (NVARCHAR(300)): địa chỉ hiện tại
- `academic_year_year` (UNIQUEIDENTIFIER): FK → academic_years.years Niên khóa đào tạo 2023-2027 (Nhóm V)
- `department_id` (UNIQUEIDENTIFIER): FK → departments.id  Khoa(Nhóm III)
- `major_id` (UNIQUEIDENTIFIER): FK → majors.id ngành đào tạo (Nhóm IV)
- `training_program_id` (UNIQUEIDENTIFIER): FK → training_programs.id Chương trình đào tạo (nhóm IV)
- `status` (VARCHAR(50)): Trạng thái hiện tại của sinh viên
- `student_classe_id` (UNIQUEIDENTIFIER): FK → student_classess.id Lớp hành chính hiện tại (nhóm II)
- `admission_year` (DATETIME2): ngày tháng nhập học
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa (xóa mềm)
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực (1: hoạt động, 0: khóa)
- `id` (UNIQUEIDENTIFIER): Khóa chính
- `code` (NVARCHAR(100)): Mã lớp (VD: IT23M
- `name` (NVARCHAR(255)): Tên lớp hành chính: IT23M
- `academic_year_id` (UNIQUEIDENTIFIER): FK → academic_years.id  Mã niên khóa đào tạo: 2023-2027; 2024-2029; (Nhóm V)
- `department_id` (UNIQUEIDENTIFIER): FK → departments.id Mã khoa
- `major_id` (UNIQUEIDENTIFIER): FK →  majors.id Mã ngành đào tạo (nhóm IV)
- `training_program_id` (UNIQUEIDENTIFIER): FK →  training_programs.id Mã chương trình đào tạo (Nhóm IV)
- `employee_id` (UNIQUEIDENTIFIER): FK  →  employees.id  Cố vấn học tập (Nhóm III)
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa (xóa mềm)
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực (1: hoạt động, 0: khóa)

## student_classe_sections
- `id` (UNIQUEIDENTIFIER (PK)): Khóa chính danh sách sv trong lớp học hành chính
- `student_id` (UNIQUEIDENTIFIER): FK →  students.id Mã sinh viên (nhóm II)
- `student_classe_id` (UNIQUEIDENTIFIER): FK →  student_classes.id Mã lớp học hành chính
- `status` (VARCHAR(50)): Trạng thái: studying, completed, dropped
- `note` (NVARCHAR(255)): Ghi chú (nếu có)
- `start_date` (DATETIME2): Bắt đầu học lớp này
- `end_date` (DATETIME2): kết thúc (NULL nếu đang học), nếu chuyển lớp sẽ có ngày kết thúc
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa (xóa mềm)
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực (1: hoạt động, 0: khóa)

## advisor_classe_sections
- `id` (UNIQUEIDENTIFIER): Khóa chính bảng cố vấn học tập
- `employee_id` (UNIQUEIDENTIFIER): FK  →  employees.id  Cố vấn học tập (Nhóm III)
- `student_classe_id` (UNIQUEIDENTIFIER): FK →  student_classes.id Mã lớp học hành chính
- `start_date` (DATETIME2): Bắt đầu học lớp này
- `end_date` (DATETIME2): kết thúc (NULL nếu đang học), nếu chuyển lớp sẽ có ngày kết thúc
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa (xóa mềm)
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực (1: hoạt động, 0: khóa)
- `id` (UNIQUEIDENTIFIER): Khóa chính
- `student_id` (UNIQUEIDENTIFIER): Sinh viên
- `status_code` (NVARCHAR(50)): Mã trạng thái
- `status_name` (NVARCHAR(100)): Tên trạng thái
- `start_date` (DATE): ngày bắt đầu
- `end_date` (DATE): ngày kết thúc
- `description` (NVARCHAR(255)): ghi chú
- `reason` (NVARCHAR(255)): Lý do
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `departments` (Khoa / Viện quản/phòng ban/... lý giảng viên và ngành học): 
- `positions` (chức vụ / vị trí làm việc): 
- `employees` (Thông tin giảng viên/ nhân viên/ phòng ban/giáo vụ/ ...): 
- `employee_positions` (Bảng trung gian lưu thời gian nhận các vị trí làm việc của từng employees, mỗi Employees có thể làm nhiều vị trí khác nhau.): 

## departments
- `id` (UNIQUEIDENTIFIER): Khoá chính
- `code` (VARCHAR(20)): Mã khoa
- `name` (NVARCHAR(100)): Tên khoa / viện
- `description` (NVARCHAR(255)): Mô tả
- `established_date` (DATE): Ngày tháng năm thành lập
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa (xóa mềm)
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực (1: hoạt động, 0: khóa)

## positions       -chức vụ / vị trí làm việc
- `id` (UNIQUEIDENTIFIER): Mã chức vụ
- `code` (NVARCHAR(100)): Mã chức vụ (VD: GV, TP, HT...)
- `name` (NVARCHAR(255)): Tên chức vụ
- `description` (NVARCHAR(255)): Mô tả chức vụ
- `level` (NVARCHAR(100) NUL): Cấp bậc
- `department_id` (UNIQUEIDENTIFIER): FK → departments.id Mã khoa (Nhóm 3)
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa (xóa mềm)
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực (1: hoạt động, 0: khóa)

## employees
- `id` (UNIQUEIDENTIFIER): Khóa chính
- `user_id` (UNIQUEIDENTIFIER): FK → users.id (nhóm I)
- `code` (VARCHAR(20)): Mã nhân viên
- `full_name` (NVARCHAR(100)): Họ tên
- `date_of_birth` (DATE): Ngày sinh
- `gender` (NVARCHAR(50)): Giới tính (1: Nam, 2: Nữ, 0: Khác)
- `email` (NVARCHAR(100)): Email
- `phone` (VARCHAR(20)): Số điện thoại
- `address` (NVARCHAR(255)): Địa chỉ
- `department_id` (UNIQUEIDENTIFIER): FK → departments.id Mã khoa (Nhóm 3)
- `position_id` (UNIQUEIDENTIFIER): FK → positions.id Mã vị trí chức vụ/công việc (Nhóm 3)
- `hire_date` (DATE): Ngày tuyển dụng
- `contract_type` (NVARCHAR(255)): Loại hợp đồng
- `salary_coefficient` (DECIMAL(4,2)): Hệ số lương
- `academic_degree` (NVARCHAR(100)): Học vị (ThS, TS)
- `academic_title` (NVARCHAR(100)): Học hàm (GS, PGS)
- `specialization` (NVARCHAR(255)): chuyên môn
- `start_date` (DATETIME2): Bắt đầu làm việc
- `end_date` (DATETIME2): kết thúc (NULL nếu chưa kết thúc)
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa (xóa mềm)
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực (1: hoạt động, 0: khóa)

## employee_positions -lưu các vị trí làm việc của từng Employees
- `id` (UNIQUEIDENTIFIER): Mã
- `employee_id` (UNIQUEIDENTIFIER): FK → employees.id  Cố vấn học tập (Nhóm III)
- `position_id` (UNIQUEIDENTIFIER): FK → positions.id Mã vị trí chức vụ/công việc (Nhóm 3)
- `description` (NVARCHAR(255)): Mô tả
- `note` (NVARCHAR(255)): Ghi chú cho vị trí này của Employee
- `start_date` (DATETIME2): Ngày bắt đầu vị trí làm việc
- `end_date` (DATETIME2): Ngày kết thúc làm việc của vị trí làm việc này, chưa kết thúc là null
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa (xóa mềm)
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực (1: hoạt động, 0: khóa)
- `majors` (Ngành đào tạo): 
- `training_programs` (Chương trình đào tạo): 
- `courses` (Môn học / Học phần): đang làm
- `training_program_courses` (Danh sách học phần của một chương trình đào tạo): chưa làm phân kỳ-môn học nào ở kỳ nào?

## majors
- `id` (UNIQUEIDENTIFIER): Khóa chính
- `department_id` (UNIQUEIDENTIFIER): FK → departments.id Mã khoa (Nhóm 3)
- `code` (NVARCHAR(100)): Mã ngành
- `name` (NVARCHAR(255)): Tên ngành
- `description` (NVARCHAR(MAX)): Mô tả ngành
- `effective_date` (DATETIME2): Ngày có hiệu lực
- `expiry_date` (DATETIME2): Ngày hết hiệu lực
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa (xóa mềm)
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực (1: hoạt động, 0: khóa)

## training_programs
- `id` (UNIQUEIDENTIFIER): Khóa chính
- `code` (NVARCHAR(100)): Mã chương trình
- `name` (NVARCHAR(255)): Tên chương trình
- `name_en` (NVARCHAR(255)): Tên chương trình tiếng anh
- `major_id` (UNIQUEIDENTIFIER): FK →  majors.id Mã ngành đào tạo (nhóm IV)
- `department_id` (UNIQUEIDENTIFIER): FK → departments.id Mã khoa (Nhóm III)
- `degree_level` (NVARCHAR(50)): Bậc đào tạo (Đại học, Cao học, Tiến sĩ)
- `education_type` (NVARCHAR(50)): Loại hình đào tạo (Chính quy, Liên thông, VB2)
- `total_credits` (DECIMAL(5,1)): Tổng tín chỉ toàn chương trình
- `required_credits` (DECIMAL(5,1)): Tín chỉ bắt buộc
- `elective_credits` (DECIMAL(5,1)): Tín chỉ tự chọn
- `internship_credits` (DECIMAL(5,1)): Tín chỉ thực tập
- `thesis_credits` (DECIMAL(5,1)): Tín chỉ khóa luận
- `admission_year` (DATE): Năm tuyển sinh
- `duration_years` (DECIMAL(5,1)): Thời gian đào tạo: 4.5 năm, 6.5 năm,..
- `max_duration_years` (DECIMAL(5,1)): Thời gian đào tạo tối đa của ngành này: 4.5 năm, 6.5 năm,..
- `effective_date` (DATE): Ngày hiệu lực chương trình
- `expiry_date` (DATE): Ngày hết hiệu lực chương trình
- `description` (NVARCHAR(MAX)): Mô tả chương trình
- `objectives` (NVARCHAR(MAX)): Mục tiêu đào tạo
- `learning_outcomes` (NVARCHAR(MAX)): Chuẩn đầu ra
- `version` (NVARCHAR(20)): Phiên bản
- `status` (NVARCHAR(20)): Trạng thái đào tạo: đang đào tạo, dừng đào tạo
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa (xóa mềm)
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực (1: hoạt động, 0: khóa)

## courses - Học phần
- `id` (UNIQUEIDENTIFIER): Khóa chính
- `department_id` (UNIQUEIDENTIFIER): FK → departments.id Mã khoa (Nhóm 3)
- `code` (NVARCHAR(100)): Mã học phần
- `name` (NVARCHAR(255)): Tên học phần
- `name_en` (NVARCHAR(255)): Tên tiếng Anh
- `credits` (DECIMAL(5,1)): Số tín chỉ
- `cource_type` (VARCHAR(20)): Phân loại môn
- `theory_hours` (DECIMAL(5,1)): Số tiết lý thuyết
- `practice_hours` (DECIMAL(5,1)): Số tiết thực hành
- `self_study_hours` (DECIMAL(5,1)): Số giờ tự học
- `internship_credits` (DECIMAL(5,1)): Số giờ thực tập
- `description` (NVARCHAR(MAX)): Mô tả học phần
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực

## training_program_courses
- `id` (UNIQUEIDENTIFIER): Khóa chính, định danh duy nhất cho mỗi bản ghi
- `training_program_id` (UNIQUEIDENTIFIER): FK → training_programs.id Mã chương trình đào tạo (Nhóm IV)
- `course_id` (UNIQUEIDENTIFIER): FK → courses.id Khóa ngoại liên kết tới học phần (Nhóm IV)
- `course_code` (NVARCHAR(100)): FK → courses.code Mã học phần (lưu dư để truy vấn nhanh, tránh join) (Nhóm IV)
- `course_name` (NVARCHAR(255)): FK → courses.name Tên học phần (Nhóm IV)
- `semester_id` (UNIQUEIDENTIFIER): FK → semesters.id Mã học kỳ (HK1_2024_2025) (nhóm V)
- `semester_code` (NVARCHAR(100)): FK → Tên học kỳ (Học kỳ 1 năm 2024–2025)
- `academic_year` (NVARCHAR(20)): Năm học (2024–2025)
- `is_required` (BIT): Xác định môn bắt buộc (1) hay tự chọn (0)
- `group_code` (NVARCHAR(50)): Mã nhóm môn tự chọn (ví dụ: AI, CNPM, HTTT...)
- `credits` (DECIMAL(5,1)): Số tín chỉ của học phần trong CTĐT
- `prerequisite_course_id` (UNIQUEIDENTIFIER): Mã môn học trước (chỉ áp dụng nếu 1 môn)
- `is_prerequisite_required` (BIT): Xác định môn tiên quyết có bắt buộc không
- `note` (NVARCHAR(500)): Ghi chú thêm về học phần
- `sort_order` (INT): Thứ tự hiển thị học phần trong chương trình
- `status` (NVARCHAR(50)): Trạng thái đào tạo: đang đào tạo, dừng đào tạo
- `academic_years` (Niên khóa đào tạo: 2023-2027; 2024-2029;): 
- `school_years` (Năm đào tạo: 2025-2026, 2026-2027, ...): 
- `semesters` (Quản lý thông tin các học kỳ của nhà trường như mã học kỳ, thời gian bắt đầu – kết thúc và trạng thái hoạt động.): 
- `course_sections` (): 
- `student_course_sections` (Quản lý danh sách sinh viên trong lớp học phần): 
- `lecturer_course_classes` (Quản lý việc phân công giảng viên dạy các lớp học phần, cho biết giảng viên nào dạy lớp nào và trạng thái phân công.): 

## academic_years
- `id` (UNIQUEIDENTIFIER): mã niên khóa niên khóa,
- `code` (NVARCHAR(50)): Mã niên khóa 2023-2027; 2024-2028; 2025-2029; ...
- `name` (NVARCHAR(100)): Tên niên khóa
- `year` (NVARCHAR(20)): Niên Khóa đào tạo: 2023-2027
- `description` (NVARCHAR(255)): Mô tả niên khóa
- `start_date` (DATE): Ngày bắt đầu học kỳ
- `end_date` (DATE): Ngày kết thúc học kỳ
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực

## school_years
- `id` (UNIQUEIDENTIFIER): Mã năm học,
- `code` (NVARCHAR(100)): Mã năm học 2025-2026, 2026-2027, ...
- `name` (NVARCHAR(255)): Tên năm
- `description` (NVARCHAR(255)): Chi tiết
- `note` (NVARCHAR(255)): Ghi chú
- `start_date` (DATE): Ngày bắt đầu học kỳ
- `end_date` (DATE): Ngày kết thúc học kỳ
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực

## semesters
- `id` (UNIQUEIDENTIFIER): Khóa chính học kỳ
- `code` (NVARCHAR(100)): Mã học kỳ (HK1_2024_2025)
- `name` (NVARCHAR(255)): Tên học kỳ (Học kỳ 1 năm 2024–2025)
- `school_year_id` (UNIQUEIDENTIFIER): FK → school_years.id   Mã năm học
- `school_year_name` (NVARCHAR(255)): FK → school_years.name Năm học (2024–2025)
- `start_date` (DATE): Ngày bắt đầu học kỳ
- `end_date` (DATE): Ngày kết thúc học kỳ
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực

## course_sections
- `id` (UNIQUEIDENTIFIER): Khóa chính của lớp học phần
- `code` (VARCHAR(100)): Mã lớp học phần (VD: IT101-01)
- `name` (NVARCHAR(255)): Tên lớp học phần
- `course_id` (UNIQUEIDENTIFIER): FK → courses.id Liên kết tới môn học
- `semester_id` (UNIQUEIDENTIFIER): FK → semesters.id Liên kết tới học kỳ (sẽ lấy được năm học)
- `room_id` (UNIQUEIDENTIFIER): FK → rooms.id Phòng học của lớp
- `building_id` (UNIQUEIDENTIFIER): FK → buildings.id Tòa nhà nơi đặt phòng học
- `max_students` (INT): Sĩ số tối đa
- `min_students` (INT): Sĩ số tối thiểu
- `class_type` (NVARCHAR(255)): Loại lớp (theory / lab / hybrid/Lớp học lại)
- `status` (NVARCHAR(50)): Trạng thái (planned / open / closed / canceled)
- `registration_start` (DATETIME2): Thời gian bắt đầu đăng ký
- `registration_end` (DATETIME2): Thời gian kết thúc đăng ký
- `note` (NVARCHAR(255)): Ghi chú thêm
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực

## student_course_sections
- `id` (UNIQUEIDENTIFIER (PK)): Khóa chính, định danh duy nhất mỗi bản ghi
- `student_id` (UNIQUEIDENTIFIER): FK → students.id
- `course_section_id` (UNIQUEIDENTIFIER): FK → course_sections.id
- `status` (VARCHAR(50)): Trạng thái: studying, completed, dropped
- `registered_at` (DATETIME): Thời điểm đăng ký học phần
- `note` (NVARCHAR(255)): Ghi chú (nếu có)
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `registration_periods` (Đợt đăng ký): 
- `course_registrations` (Chi tiết đăng ký): 
- `equivalent_courses` (Môn tương đương): 

## registration_periods (Đợt đăng ký)
- `id` (UNIQUEIDENTIFIER): Khóa chính (Default: NEWSEQUENTIALID()).
- `name` (NVARCHAR(200)): Tên đợt đăng ký (VD: "Đợt 1 - Học kỳ 2").
- `semester_id` (UNIQUEIDENTIFIER): Khóa ngoại → semesters.id (Nhóm V).
- `start_time` (DATETIME2): Thời điểm bắt đầu mở cổng.
- `end_time` (DATETIME2): Thời điểm tự động khóa cổng.
- `target_config` (NVARCHAR(MAX)): Lưu cấu hình đối tượng (JSON): Khóa, Khoa....
- `max_credits` (TINYINT): Số tín chỉ tối đa được đăng ký (Mặc định: 25).
- `min_credits` (TINYINT): Số tín chỉ tối thiểu (Mặc định: 12).
- `allow_retake` (BIT): Cho phép học lại/cải thiện hay không.
- `is_active` (BIT): Trạng thái đóng/mở thủ công.
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực

## course_registrations (Chi tiết đăng ký)
- `id` (UNIQUEIDENTIFIER): Khóa chính (Default: NEWSEQUENTIALID())
- `student_id` (UNIQUEIDENTIFIER): FK liên kết với bảng students
- `course_class_id` (UNIQUEIDENTIFIER): FK liên kết với bảng course_classes
- `registration_period_id` (UNIQUEIDENTIFIER): FK liên kết với bảng registration_periods
- `registration_type` (TINYINT): 1: Học mới; 2: Học lại; 3: Cải thiện
- `replaced_grade_id` (UNIQUEIDENTIFIER): ID điểm cũ nếu đăng ký học lại/cải thiện
- `registered_at` (DATETIME2): Thời điểm thực hiện đăng ký
- `status` (TINYINT): 1: Thành công; 2: Chờ thanh toán; 3: Đã hủy
- `is_paid` (BIT): Đã thanh toán học phí chưa (Đồng bộ từ Nhóm IX)
- `row_version` (ROWVERSION): Xử lý tranh chấp đăng ký cùng lúc
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa

## equivalent_courses (Môn tương đương)
- `id` (UNIQUEIDENTIFIER): Khóa chính
- `original_course_id` (UNIQUEIDENTIFIER): FK liên kết bảng courses (Môn cũ/gốc)
- `equivalent_course_id` (UNIQUEIDENTIFIER): FK liên kết bảng courses (Môn mới/thay thế)
- `equivalence_type` (TINYINT): 1: Thay thế hoàn toàn; 2: Tương đương song song
- `effect_date` (DATE): Ngày bắt đầu áp dụng
- `is_active` (BIT): Trạng thái sử dụng (1: Đang áp dụng)
- `note` (NVARCHAR(500)): Lý do tương đương
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa

## tóm tắt
- `Buildings` (Bảng các tòa nhà): 
- `Floors` (Quản lý tầng): 
- `Rooms` (Lưu thông tin chi tiết về phòng học: sức chứa, loại phòng, trạng thái và trang thiết bị): 
- `Schedules` (Lưu lịch học cụ thể cho từng lớp học phần theo ngày, phòng và ca học): 
- `Time_slots` (Lưu thông tin ca học (khung giờ bắt đầu – kết thúc)): 
- `calendar_days` (Lưu thông tin ngày làm việc, hoặc ngày nghỉ, buổi nghỉ (0.5 day), 0.25 day nghỉ, ...): 

## Buildings
- `id` (UNIQUEIDENTIFIER): Khóa chính
- `code` (NVARCHAR(100)): Mã tòa nhà — duy nhất
- `name` (NVARCHAR(255)): Tên tòa nhà
- `address` (NVARCHAR(200)): Địa chỉ/ vị trí trong khuôn viên trường
- `total_floors` (TINYINT): Tổng số tầng
- `building_type` (VARCHAR(10)): Loại toà nhà
- `description` (NVARCHAR(255)): Mô tả chức năng sử dụng
- `note` (NVARCHAR(255)): Ghi chú vận hành
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực

## Floor– Quản lý tầng của tòa nhà
- `id` (UNIQUEIDENTIFIER): Định danh duy nhất cho mỗi phòngng
- `code` (NVARCHAR(100)): Mã ngắn gọn để nhận diện nhanh (VD: A101)-vd: p707
- `name` (NVARCHAR(255)): Tên đầy đủ của phòng (có thể trùng với mã hoặc chi tiết hơn)
- `floornumber` (INT): tầng số
- `building_id` (UNIQUEIDENTIFIER): FK → buildings.id Mã khoa (Nhóm 7) -- liên kết tới bảng buildings
- `description` (NVARCHAR(255)): Thông tin bổ sung về phòng
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực

## Rooms – Phòng học
- `id` (UNIQUEIDENTIFIER): Định danh duy nhất cho mỗi phòngng
- `code` (NVARCHAR(100)): Mã ngắn gọn để nhận diện nhanh (VD: A101)-vd: p707
- `name` (NVARCHAR(255)): Tên đầy đủ của phòng (có thể trùng với mã hoặc chi tiết hơn)
- `building_id` (UNIQUEIDENTIFIER): FK → buildings.id Mã khoa (Nhóm 7) -- liên kết tới bảng buildings
- `floor_floornumber` (INT): FK → floors.floornumber Xác định vị trí phòng trong tòa nhà
- `capacity` (INT): Số lượng sinh viên tối đa phòng có thể chứa
- `type` (NVARCHAR(50)): Phân loại phòng (lý thuyết, lab, phòng máy, xưởng thực thành...)
- `status` (NVARCHAR(50)): Tình trạng sử dụng của phòng (đang dùng, bảo trì...)
- `has_projector` (BIT): 1: có, 0: không
- `has_air_conditioner` (BIT): 1: có, 0: không
- `has_computer` (BIT): 1: phòng máy, 0: phòng thường
- `description` (NVARCHAR(255)): Thông tin bổ sung về phòng
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực

## schedules
- `id` (UNIQUEIDENTIFIER): Khóa chính
- `course_section_id` (UNIQUEIDENTIFIER): FK → course_sections.id Mã lớp học phần (là lớp ghép hoặc ko ghép) (nhóm 5)
- `employee_id` (UNIQUEIDENTIFIER): FK  →  employees.id  Cố vấn học tập (Nhóm III)
- `room_id` (UNIQUEIDENTIFIER): FK  →  rooms.id Phòng
- `day_of_week` (INT): Thứ trong tuần
- `date` (UNIQUEIDENTIFIER): Ngày cụ thể (dùng cho lịch chi tiết)
- `shift` (NVARCHAR(50)): Ca học (Sáng / Chiều / Tối)
- `start_period` (INT): – Tiết bắt đầu (VD: 1)
- `end_period` (INT): – Tiết kết thúc (VD: 3)
- `number_of_periods` (INT): – Số tiết (có thể tính: end - start + 1)
- `start_date` (DATETIME2): Thời gian bắt đầu của học phần
- `end_date` (DATETIME2): Thời gian kết thúc của học phần
- `mode` (NVARCHAR(100)): Hình thức: ONLINE / OFFLINE / HYBRID
- `status` (NVARCHAR(255)): Trạng thái:DRAFT (lịch nháp)/OFFICIAL (chính thức)/CANCELLED (hủy)/COMPLETED (đã dạy)
- `description` (NVARCHAR(255)): Thông tin bổ sung về phòng
- `schedule_status` (VARCHAR(50)): Trạng thái lịch
- `note` (NVARCHAR(255)): Ghi chú: Đổi phòng học, đổi giờ học lùi lại, học bù, ...
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực

## time_slots
- `id` (UNIQUEIDENTIFIER): Khóa chính của ca học.
- `slot_code` (NVARCHAR(50)): Mã ca học (Ca1, Ca2, Sáng 1, …).
- `grade_components` (Thành phần điểm (chuyên cần,kiểm tra thường xuyên, giữa kỳ, cuối kỳ…)): 
- `student_component_grades` ((Điểm thành phần sinh viên)): 
- `student_summaries` ((Tổng kết học phần)): 
- `grade_scales` ((Thang điểm quy đổi)): 

## grade_components
- `id` (UNIQUEIDENTIFIER): Khóa chính.
- `course_class_id` (UNIQUEIDENTIFIER): Khóa ngoại → course_classes.id (Nhóm V).
- `component_code` (VARCHAR(20)): Mã thành phần (CC,KTTX, GK, CK,...).
- `component_name` (NVARCHAR(50)): Tên thành phần (Chuyên cần, Giữa kỳ, KTTTX, Cuối kỳ..).
- `weight_percentage` (DECIMAL(5, 2)): Trọng số (%) của thành phần điểm= Tổng hết là 100%
 (Chuyên cần: 10%, Giữa kỳ:15%, KTTTX:25%, Cuối kỳ:50%)
- `min_score` (DECIMAL(4, 2)): Điểm tối thiểu để đạt thành phần này.
- `max_score` (DECIMAL(4, 2)): Điểm tối đa (thường là 10.00).
- `is_required` (BIT): 1: Bắt buộc phải có điểm; 0: Không bắt buộc.
- `input_order` (INT): Thứ tự hiển thị khi nhập điểm.
- `is_active` (BIT): Trạng thái hiệu lực.
- `created_at` (DATETIME2): Thời điểm tạo.
- `updated_at` (DATETIME2): Thời điểm cập nhật.
- `created_by` (UNIQUEIDENTIFIER): Người tạo.
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật.
- `deleted_at` (DATETIME2): Thời điểm xóa mềm.
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa

## student_component_grades
- `id` (UNIQUEIDENTIFIER): Khóa chính.
- `registration_id
course_section_id` (UNIQUEIDENTIFIER): Khóa ngoại → course_registrations.id (Nhóm VI).
FK  → course_sections.id  FK Quản lý thông tin các lớp học phần (khác lớp sinh hoạt)
- `component_id
grade_component_id` (UNIQUEIDENTIFIER): Khóa ngoại → grade_components.id.
FK  → grade_components.id
- `score` (DECIMAL(4, 2)): Điểm số thực tế (0.00 - 10.00).
- `is_retake` (BIT): Có phải điểm thi lại/cải thiện không.
- `is_locked` (BIT): 1: Đã khóa (không được sửa); 0: Đang nhập.
- `note` (NVARCHAR(255)): Ghi chú (Vắng thi, hoãn thi...).
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực

## student_summaries
- `id` (UNIQUEIDENTIFIER): Khóa chính.
- `registration_id
course_section_id` (UNIQUEIDENTIFIER): Khóa ngoại → course_registrations.id (Nhóm VI).
FK  → course_sections.id  FK Quản lý thông tin các lớp học phần "Lập trình web 1"(khác lớp sinh hoạt)
- `student_component_grade_id` (UNIQUEIDENTIFIER): 
- `total_score` (DECIMAL(4, 2)): Điểm tổng kết hệ 10 (Sau khi nhân trọng số).
- `scale_id` (UNIQUEIDENTIFIER): Khóa ngoại → grade_scales.id.
- `letter_grade` (VARCHAR(2)): Điểm chữ (A, B+, C...).
- `gpa_value` (DECIMAL(3, 2)): Điểm hệ 4.
- `result` (VARCHAR(10)): Kết quả cuối cùng (PASS/FAIL).
- `is_finalized` (BIT): Trạng thái chốt điểm để đưa vào bảng điểm tổng kết.
- `created_at` (DATETIME2): Thời điểm tạo.
- `updated_at` (DATETIME2): Thời điểm cập nhật.
- `created_by` (UNIQUEIDENTIFIER): Người tạo.
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật.
- `deleted_at` (DATETIME2): Thời điểm xóa mềm.
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực

## grade_scales
- `id` (UNIQUEIDENTIFIER): Khóa chính.
- `scale_code` (VARCHAR(10)): Mã thang điểm (A, B+, C...).
- `min_score` (DECIMAL(4, 2)): Cận dưới điểm hệ 10.
- `max_score` (DECIMAL(4, 2)): Cận trên điểm hệ 10.
- `letter_grade` (VARCHAR(2)): Điểm chữ tương ứng.
- `gpa_value` (DECIMAL(3, 2)): Điểm hệ 4 tương ứng.
- `is_pass` (BIT): Điểm này có được tính là đạt hay không.
- `is_active` (BIT): Trạng thái hiệu lực.
- `created_at` (DATETIME2): Thời điểm tạo.
- `updated_at` (DATETIME2): Thời điểm cập nhật.
- `created_by` (UNIQUEIDENTIFIER): Người tạo.
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật.
- `deleted_at` (DATETIME2): Thời điểm xóa mềm.
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `tuition_fees` ((Mức định mức học phí)): 
- `student_tuition` ((Học phí sinh viên theo học kỳ)): 
- `payments` ((Lịch sử giao dịch thanh toán)): 

## tuition_fees (Mức học phí theo tín chỉ / chương trình)
- `id` (UNIQUEIDENTIFIER): Khóa chính.
- `program_id` (UNIQUEIDENTIFIER): Liên kết với bảng Chương trình đào tạo.
- `course_year` (VARCHAR(10)): Khóa học (Ví dụ: K23, K24).
- `price_per_credit` (DECIMAL(15, 2)): Đơn giá cho mỗi tín chỉ.
- `base_tuition` (DECIMAL(15, 2)): Học phí cố định mỗi kỳ (nếu có).
- `effective_date` (DATE): Ngày bắt đầu áp dụng mức phí.
- `is_active` (BIT): Trạng thái hiệu lực.
- `created_at` (DATETIME2): Thời điểm tạo bản ghi.
- `updated_at` (DATETIME2): 
- `created_by` (UNIQUEIDENTIFIER): Người tạo định mức.
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật định mức.
- `deleted_at` (DATETIME2): Thời điểm xóa mềm.
- `deleted_by` (UNIQUEIDENTIFIER): Người thực hiện xóa.

## student_tuition(Học phí sinh viên theo học kỳ)
- `id` (UNIQUEIDENTIFIER): Khóa chính.
- `student_id` (UNIQUEIDENTIFIER): Liên kết với bảng sinh viên.
- `semester_id` (UNIQUEIDENTIFIER): Liên kết với bảng học kỳ.
- `tuition_fee_id` (UNIQUEIDENTIFIER): FK -> tuition_fees
- `total_credits` (INT): Tổng số tín chỉ sinh viên đăng ký trong kỳ.
- `raw_amount` (DECIMAL(15, 2)): Tổng tiền gốc (tín chỉ x đơn giá).
- `scholarship_deduction` (DECIMAL(15, 2)): Số tiền được trừ từ học bổng.
- `exemption_amount` (DECIMAL(15, 2)): Số tiền được miễn giảm chính sách.
- `net_amount` (DECIMAL(15, 2)): Số tiền thực nộp (gốc - giảm – học bổng).
- `paid_amount` (DECIMAL(15, 2)): Tổng số tiền sinh viên đã nộp.
- `debt_amount` (DECIMAL(15, 2)): Số tiền còn nợ.
- `status` (TINYINT): Trạng thái: 1-PAID, 2-PARTIAL, 3-DEBT, 4-OVERDUE.
- `deadline` (DATE): Hạn chót hoàn thành học phí.
- `is_active` (BIT): Trạng thái hiệu lực.
- `created_at` (DATETIME2): Thời điểm tạo bản ghi.
- `updated_at` (DATETIME2): Thời điểm cập nhật (Khi đóng thêm tiền).
- `created_by` (UNIQUEIDENTIFIER): Người tạo/Hệ thống tạo.
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật.
- `deleted_at` (DATETIME2): Thời điểm xóa mềm.
- `deleted_by` (UNIQUEIDENTIFIER): Người thực hiện xóa.

## payments (Lịch sử thanh toán học phí)
- `id` (UNIQUEIDENTIFIER): Khóa chính giao dịch.
- `tuition_id` (UNIQUEIDENTIFIER): Liên kết với bảng student_tuition.
- `amount_paid` (DECIMAL(15, 2)): Số tiền nộp trong lần giao dịch này.
- `payment_date` (DATETIME2): Ngày giờ thực tế thực hiện giao dịch.
- `payment_method` (TINYINT): 1-Bank Transfer, 2-Cash, 3-E-wallet.
- `payment_status` (VARCHAR(20)): Trạng thái giao dịch ("PENDING", SUCCESS", FAILED","REFUNDED", "CANCELLED")
- `transaction_ref` (VARCHAR(100)): Mã tham chiếu/đối soát ngân hàng.
- `cashier_id` (UNIQUEIDENTIFIER): Người thu tiền hoặc hệ thống tự động.
- `notes` (NVARCHAR(MAX)): Ghi chú thêm.
- `is_active` (BIT): Trạng thái giao dịch (1: Hợp lệ, 0: Đã hủy).
- `created_at` (DATETIME2): Thời điểm ghi nhận vào hệ thống.
- `updated_at` (DATETIME2): Thời điểm cập nhật cuối.
- `created_by` (UNIQUEIDENTIFIER): Người thực hiện ghi nhận.
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật thông tin.
- `deleted_at` (DATETIME2): Thời điểm hủy/xóa giao dịch.
- `deleted_by` (UNIQUEIDENTIFIER): Người thực hiện hủy.
- `exam_types` (Loại kỳ thi): 
- `exams` (Lịch thi): 
- `exam_rooms` (Phòng thi): 
- `exam_registrations` (Danh sách thí sinh): 
- `exam_results` (Kết quả thi): 
- `exam_papers` (Đề thi): 
- `id` (UNIQUEIDENTIFIER): Khóa chính
- `name` (NVARCHAR(100)): Tên loại kỳ thi (Giữa kỳ, Cuối kỳ...)
- `description` (NVARCHAR(MAX)): Mô tả chi tiết
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực

## 2: exams (Lịch thi)
- `id` (UNIQUEIDENTIFIER): Khóa chính.
- `exam_type_id` (UNIQUEIDENTIFIER): Khóa ngoại → exam_types.id.
- `course_class_id` (UNIQUEIDENTIFIER): Khóa ngoại → courses.id (Đồng bộ Nhóm IV).
- `semester_id` (UNIQUEIDENTIFIER): Khóa ngoại → semesters.id (Đồng bộ Nhóm V).
- `exam_date` (DATE): Ngày tổ chức thi.
- `start_time` (TIME): Giờ bắt đầu.
- `duration_minutes` (SMALLINT): Thời gian làm bài
- `end_time` (TIME): Thời gian kết thúc
- `exam_format` (VARCHAR(20)): Thể loại thi( trắc nghiệm, thi máy, vấn đáp, thực hành,..)
- `exam_status` (VARCHAR(20)): Trạng thái thi(Đã lên lịch, đang diễn ra, kết thúc, hoãn thi,...)
- `supervisor_count` (TINYINT): Số lượng cán bộ coi thi
- `created_at` (DATETIME2): Thời điểm tạo.
- `updated_at` (DATETIME2): Thời điểm cập nhật.
- `created_by` (UNIQUEIDENTIFIER): Người tạo.
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật.
- `deleted_at` (DATETIME2): Thời điểm xóa.
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa.
- `is_active` (BIT): Trạng thái hiệu lực.

## 3: exam_rooms (Phòng thi)
- `id` (UNIQUEIDENTIFIER): Khóa chính
- `exam_id` (UNIQUEIDENTIFIER): Khóa ngoại (Liên kết exams)
- `room_id` (UNIQUEIDENTIFIER): Khóa ngoại (Liên kết rooms.id)
- `capacity` (INT): Sức chứa
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực

## 4: exam_registrations (Danh sách thí sinh)
- `id` (UNIQUEIDENTIFIER): Khóa chính
- `exam_id` (UNIQUEIDENTIFIER): Khóa ngoại (Liên kết exams)
- `exam_room_id` (UNIQUEIDENTIFIER): Khóa ngoại (Liên kết exam_rooms)
- `student_id` (UNIQUEIDENTIFIER): ID sinh viên
- `roll_number` (VARCHAR(20)): Số báo danh
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực

## 5: exam_results (Kết quả thi)
- `id` (UNIQUEIDENTIFIER): Khóa chính
- `registration_id` (UNIQUEIDENTIFIER): Khóa ngoại (Liên kết exam_registrations)
- `score` (DECIMAL(4, 2)): Điểm số
- `status` (NVARCHAR(50)): Trạng thái (Đạt, Vắng, Vi phạm...)
- `graded_by` (UNIQUEIDENTIFIER): Người chấm điểm
- `graded_at` (DATETIME): Thời gian chấm điểm
- `is_locked` (BIT): Đã chốt điểm thi
- `appeal_status` (VARCHAR(20)): Trạng thái phúc khảo
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực

## 6: exam_papers (Đề thi)
- `id` (UNIQUEIDENTIFIER): Khóa chính
- `exam_id` (UNIQUEIDENTIFIER): Khóa ngoại (Liên kết exams)
- `paper_code` (VARCHAR(20)): Mã đề thi
- `file_url` (NVARCHAR(500)): Đường dẫn file đề
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `graduation_conditions` ((Điều kiện xét tốt nghiệp)): 
- `graduation_results` ((Kết quả xét tốt nghiệp)): 
- `id` (UNIQUEIDENTIFIER): Khóa chính
- `program_id` (UNIQUEIDENTIFIER): chương trình áp dụng
- `applied_cohort` (NVARCHAR(10)): Khóa áp dụng (K22, K23, …)
- `min_total_credits` (INT): Số tín chỉ tối thiểu
- `min_gpa` (DECIMAL(3,2)): GPA tối thiểu
- `max_failed_credits` (INT): Số tín chỉ nợ tối đa
- `english_requirement` (NVARCHAR(100)): Chuẩn ngoại ngữ
- `it_requirement` (NVARCHAR(100)): Chuẩn tin học
- `conduct_required` (NVARCHAR(50)): Hạnh kiểm yêu cầu
- `note` (NVARCHAR(MAX)): Ghi chú
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực
- `id` (UNIQUEIDENTIFIER): Khóa chính
- `student_id` (UNIQUEIDENTIFIER): Sinh viên được xét
- `condition_id` (UNIQUEIDENTIFIER): Điều kiện xét áp dụng
- `gpa` (DECIMAL(3,2)): GPA tại thời điểm xét
- `total_credits` (INT): Tổng tín chỉ tích lũy
- `failed_credits` (INT): Số tín chỉ chưa đạt
- `result` (TINYINT): Kết quả (Đạt / Không đạt)
- `classification` (TINYINT): Xếp loại tốt nghiệp
- `decision_date` (DATE): Ngày xét
- `reviewer` (UNIQUEIDENTIFIER): Người/phòng xét
- `note` (NVARCHAR(MAX)): Ghi chú
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực
- `notifications` (Lưu trữ nội dung thông báo chung của hệ thống.): 
- `user_notifications` (Quản lý trạng thái nhận và đọc thông báo của từng người dùng.): 
- `logs` (Nhật ký ghi lại các hành động tác động vào dữ liệu hệ thống.): 
- `settings` (Quản lý các tham số cấu hình toàn hệ thống.): 
- `id` (UNIQUEIDENTIFIER): Khóa chính
- `title` (NVARCHAR(255)): Tiêu đề thông báo
- `content` (NVARCHAR(MAX)): Nội dung thông báo
- `type_id` (UNIQUEIDENTIFIER): Loại thông báo
- `target_role_id` (UNIQUEIDENTIFIER): Khóa ngoại → roles.id (Nhóm I) (Đối tượng nhận).
- `created_at` (DATETIME2): Thời điểm tạo
- `updated_at` (DATETIME2): Thời điểm cập nhật
- `created_by` (UNIQUEIDENTIFIER): Người tạo
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `deleted_at` (DATETIME2): Thời điểm xóa
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa
- `is_active` (BIT): Trạng thái hiệu lực
- `id` (UNIQUEIDENTIFIER): Khóa chính.
- `user_id` (UNIQUEIDENTIFIER): Khóa ngoại → users.id (Người nhận).
- `notification_id` (UNIQUEIDENTIFIER): Khóa ngoại → notifications.id.
- `is_read` (BIT): 1: Đã đọc, 0: Chưa đọc.
- `read_at` (DATETIME2): Thời điểm người dùng đọc thông báo.
- `is_active` (BIT): Trạng thái hiệu lực.
- `created_at` (DATETIME2): Thời điểm thông báo được gửi tới user.
- `updated_at` (DATETIME2): Thời điểm cập nhật trạng thái.
- `deleted_at` (DATETIME2): Thời điểm user xóa/ẩn thông báo khỏi danh sách.
- `deleted_by` (UNIQUEIDENTIFIER): Người thực hiện xóa (thường là chính user).
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `id` (UNIQUEIDENTIFIER): Khóa chính
- `user_id` (UNIQUEIDENTIFIER): Người thực hiện FK - > user_id
- `action` (NVARCHAR(100)): Hành động
- `table_name` (NVARCHAR(100)): Bảng bị tác động
- `record_id` (UNIQUEIDENTIFIER): Bản ghi liên quan
- `description` (NVARCHAR(MAX)): Mô tả chi tiết
- `created_at` (DATETIME2): Thời điểm ghi log
- `is_active` (BIT): Trạng thái hiệu lực.
- `created_at` (DATETIME2): Thời điểm thông báo được gửi tới user.
- `updated_at` (DATETIME2): Thời điểm cập nhật trạng thái.
- `deleted_at` (DATETIME2): Thời điểm user xóa/ẩn thông báo khỏi danh sách.
- `deleted_by` (UNIQUEIDENTIFIER): Người thực hiện xóa (thường là chính user).
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật
- `id` (UNIQUEIDENTIFIER): Khóa chính.
- `key` (NVARCHAR(100)): Tên khóa cấu hình (Ví dụ: MAX_CREDITS_PER_SEMESTER).
- `value` (NVARCHAR(MAX)): Giá trị của cấu hình.
- `description` (NVARCHAR(255)): Mô tả tác dụng của cấu hình.
- `is_active` (BIT): Cấu hình có đang được áp dụng hay không.
- `created_at` (DATETIME2): Thời điểm tạo cấu hình.
- `updated_at` (DATETIME2): Thời điểm cập nhật cấu hình lần cuối.
- `created_by` (UNIQUEIDENTIFIER): Người tạo cấu hình.
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật cấu hình.
- `deleted_at` (DATETIME2): Thời điểm user xóa/ẩn cấu hình hệ thống.
- `deleted_by` (UNIQUEIDENTIFIER): Người thực hiện xóa (thường là chính user).
- `email_templates` (Lưu trữ các mẫu email (tiêu đề, nội dung HTML) dùng chung.): 
- `email_attachments` (Quản lý các tệp tin đính kèm (PDF, bảng điểm...) gắn với email.): 
- `email_groups` (Định nghĩa nhóm người nhận (theo lớp, khoa, hoặc loại đối tượng).): 
- `email_queue` (Hàng đợi chứa các email đang chờ hệ thống gửi tự động.): 
- `smtp_configs` (Lưu cấu hình kết nối máy chủ gửi email (SMTP).): 
- `email_logs` (Nhật ký lưu lại lịch sử và kết quả của các email đã thực hiện gửi.): 

## email_templates
- `id` (UNIQUEIDENTIFIER): Khóa chính mẫu email.
- `name` (NVARCHAR(255)): Tên mẫu email.
- `subject` (NVARCHAR(255)): Tiêu đề mặc định của email.
- `body_html` (NVARCHAR(MAX)): Nội dung email định dạng HTML.
- `is_active` (BIT): Trạng thái sử dụng.
- `created_at` (DATETIME2): Thời điểm tạo.
- `updated_at` (DATETIME2): Thời điểm cập nhật.
- `created_by` (UNIQUEIDENTIFIER): Người tạo mẫu.
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật cuối.
- `deleted_at` (DATETIME2): Thời điểm xóa mềm.
- `deleted_by` (UNIQUEIDENTIFIER): Người thực hiện xóa.

## email_attachments
- `id` (UNIQUEIDENTIFIER): Khóa chính.
- `email_queue_id` (UNIQUEIDENTIFIER): Thuộc email_queue.
- `file_name` (NVARCHAR(255)): Tên file.
- `file_path` (NVARCHAR(500)): Đường dẫn lưu trữ.
- `file_type` (NVARCHAR(50)): Loại file.
- `is_active` (BIT): Trạng thái.
- `created_at` (DATETIME2): Thời điểm tạo.
- `updated_at` (DATETIME2): Thời điểm cập nhật.
- `created_by` (UNIQUEIDENTIFIER): Người tạo đính kèm.
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật.
- `deleted_at` (DATETIME2): Thời điểm xóa.
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa.

## email_groups
- `id` (UNIQUEIDENTIFIER): Khóa chính.
- `group_name` (NVARCHAR(200)): Tên nhóm người nhận.
- `group_type` (NVARCHAR(100)): Loại nhóm (Lớp/Khoa/SV).
- `description` (NVARCHAR(500)): Mô tả nhóm.
- `is_active` (BIT): Trạng thái hiệu lực.
- `created_at` (DATETIME2): Thời điểm tạo.
- `updated_at` (DATETIME2): Thời điểm cập nhật.
- `created_by` (UNIQUEIDENTIFIER): Người tạo nhóm.
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật nhóm.
- `deleted_at` (DATETIME2): Thời điểm xóa mềm.
- `deleted_by` (UNIQUEIDENTIFIER): Người thực hiện xóa.

## email_queue
- `id` (UNIQUEIDENTIFIER): Khóa chính hàng đợi.
- `recipient_email` (NVARCHAR(255)): Email người nhận.
- `template_id` (UNIQUEIDENTIFIER): Khóa ngoại → email_templates.id.
- `status` (TINYINT): Trạng thái (1: PENDING, 2: SENT, 3: FAILED).
- `retry_count` (INT): Số lần gửi lại.
- `scheduled_at` (DATETIME2): Thời gian dự kiến gửi.
- `is_active` (BIT): Trạng thái hiệu lực của yêu cầu.
- `created_at` (DATETIME2): Thời điểm tạo lệnh.
- `updated_at` (DATETIME2): Thời điểm cập nhật trạng thái.
- `created_by` (UNIQUEIDENTIFIER): Người/Hệ thống kích hoạt lệnh.
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật trạng thái.
- `deleted_at` (DATETIME2): Thời điểm hủy lệnh gửi.
- `deleted_by` (UNIQUEIDENTIFIER): Người thực hiện hủy.

## smtp_configs
- `id` (UNIQUEIDENTIFIER): Khóa chính cấu hình.
- `host` (NVARCHAR(255)): Máy chủ SMTP.
- `port` (INT): Cổng SMTP.
- `username` (NVARCHAR(255)): Tên đăng nhập.
- `password` (NVARCHAR(255)): Mật khẩu (đã mã hóa).
- `encryption` (NVARCHAR(50)): TLS / SSL.
- `is_active` (BIT): Cấu hình đang sử dụng.
- `created_at` (DATETIME2): Thời điểm tạo.
- `updated_at` (DATETIME2): Thời điểm cập nhật.
- `created_by` (UNIQUEIDENTIFIER): Người tạo cấu hình.
- `updated_by` (UNIQUEIDENTIFIER): Người cập nhật.
- `deleted_at` (DATETIME2): Thời điểm xóa.
- `deleted_by` (UNIQUEIDENTIFIER): Người xóa.

## email_logs
- `id` (UNIQUEIDENTIFIER): Khóa chính log email.
- `template_id` (UNIQUEIDENTIFIER): Khóa ngoại → email_templates.id.
- `sender_email` (VARCHAR(255)): Email người gửi.
- `recipient_email` (VARCHAR(255)): Email người nhận.
- `subject` (NVARCHAR(500)): Tiêu đề email đã gửi.
- `body_html` (NVARCHAR(MAX)): Nội dung email đã gửi.
- `status` (TINYINT): Trạng thái (1: SUCCESS, 2: FAILED).
- `error_message` (NVARCHAR(MAX)): Thông báo lỗi nếu có.
- `sent_at` (DATETIME2): Thời điểm gửi thành công.

