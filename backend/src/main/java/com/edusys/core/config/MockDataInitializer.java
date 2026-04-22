package com.edusys.core.config;

import com.edusys.modules.academic.entity.Major;
import com.edusys.modules.academic.entity.TrainingProgram;
import com.edusys.modules.academic.repository.MajorRepository;
import com.edusys.modules.academic.repository.TrainingProgramRepository;
import com.edusys.modules.scheduling.entity.AcademicYear;
import com.edusys.modules.scheduling.repository.AcademicYearRepository;
import com.edusys.modules.students.entity.StudentClass;
import com.edusys.modules.students.repository.StudentClassRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class MockDataInitializer implements CommandLineRunner {

    private final MajorRepository majorRepository;
    private final StudentClassRepository studentClassRepository;
    private final AcademicYearRepository academicYearRepository;
    private final TrainingProgramRepository trainingProgramRepository;
    private final com.edusys.modules.academic.repository.CourseRepository courseRepository;
    private final com.edusys.modules.staff.repository.DepartmentRepository departmentRepository;
    private final org.springframework.jdbc.core.JdbcTemplate jdbcTemplate;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        log.info("Starting mock data initialization...");
        
        // Final Encoding Fix: Force ALTER TABLE for Courses if they were created as VARCHAR
        log.info("Running manual SQL migration to ensure Unicode support...");
        try {
            jdbcTemplate.execute("ALTER TABLE courses ALTER COLUMN name NVARCHAR(255) NOT NULL");
            jdbcTemplate.execute("ALTER TABLE courses ALTER COLUMN name_en NVARCHAR(255)");
            jdbcTemplate.execute("ALTER TABLE courses ALTER COLUMN description NVARCHAR(500)");
            log.info("SQL migration successful: Columns converted to NVARCHAR.");
        } catch (Exception e) {
            log.warn("SQL migration skipped or failed (columns might already be NVARCHAR): {}", e.getMessage());
        }

        List<Major> majors = majorRepository.findAll();
        if (majors.isEmpty()) {
            log.warn("No majors found, skipping class seeding.");
        } else {
            AcademicYear currentYear = academicYearRepository.findAll().stream()
                    .findFirst()
                    .orElse(null);

            for (Major major : majors) {
                long existingCount = studentClassRepository.findByMajorId(major.getId()).size();
                if (existingCount < 2) {
                    log.info("Seeding 2 classes for major: {}", major.getName());
                    TrainingProgram program = trainingProgramRepository.findByMajorId(major.getId())
                            .stream().findFirst().orElse(null);
                    createClass(major, "01", currentYear, program);
                    createClass(major, "02", currentYear, program);
                }
            }
        }
        
        seedCourses();
        
        log.info("Mock data initialization complete.");
    }

    private void seedCourses() {
        log.info("Updating 100 sample courses for encoding fix (SAFE update-or-create)...");
        
        List<com.edusys.modules.staff.entity.Department> depts = departmentRepository.findAll();
        if (depts.isEmpty()) return;

        String[] subjects = {
            "L\u1EADp tr\u00ECnh", "C\u01A1 s\u1EDF d\u1EEF li\u1EC7u", "Ph\u00E2n t\u00EDch h\u1EC7 th\u1ED1ng", "M\u1EA1ng m\u00E1y t\u00EDnh", 
            "Kinh t\u1EBF", "Qu\u1EA3n tr\u1ECB", "Marketing", "T\u00E0i ch\u00EDnh", "K\u1EBF to\u00E1n", 
            "Ti\u1EBFng Anh", "To\u00E1n", "V\u1EADt l\u00FD", "Ph\u00E1p lu\u1EADt", "K\u1EF9 n\u0103ng m\u1EC1m"
        };

        for (int i = 1; i <= 100; i++) {
            com.edusys.modules.staff.entity.Department dept = depts.get(i % depts.size());
            String subject = subjects[i % subjects.length];
            String code = dept.getCode() + String.format("%03d", (i / depts.size()) + 100);
            
            com.edusys.modules.academic.entity.Course course = courseRepository.findByCode(code)
                .orElse(com.edusys.modules.academic.entity.Course.builder().code(code).build());

            course.setName(subject + " " + i);
            course.setCredits(2 + (i % 3));
            course.setTheoryHours(30 + (i % 3) * 15);
            course.setPracticeHours((i % 2 == 0) ? 30 : 0);
            course.setDepartment(dept);
            course.setDescription("M\u00F4 t\u1EA3 chi ti\u1EBFt cho m\u00F4n h\u1ECDc " + subject + " - M\u00E3 s\u1ED1 " + i);
            
            courseRepository.save(course);
        }
        log.info("Successfully updated/seeded 100 courses with Unicode encoding.");
    }

    private void createClass(Major major, String suffix, AcademicYear year, TrainingProgram program) {
        String code = major.getCode() + suffix;
        
        if (studentClassRepository.existsByCode(code)) {
            return;
        }

        StudentClass studentClass = StudentClass.builder()
                .code(code)
                .name("Lá»›p " + major.getName() + " " + suffix)
                .major(major)
                .department(major.getDepartment())
                .academicYear(year)
                .trainingProgram(program)
                .build();
        
        studentClass.setIsActive(true);
        studentClassRepository.save(studentClass);
    }
}
