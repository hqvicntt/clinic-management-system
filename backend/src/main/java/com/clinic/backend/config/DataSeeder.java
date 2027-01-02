package com.clinic.backend.config;

import com.clinic.backend.entity.*;
import com.clinic.backend.enums.Role;
import com.clinic.backend.enums.ScheduleStatus;
import com.clinic.backend.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Component
@RequiredArgsConstructor // Lombok generates a constructor for all 'final' fields (Constructor Injection)
@Slf4j // Enables logging via log.info(...)
public class DataSeeder implements CommandLineRunner {
    private final UserRepository userRepository;
    private final SpecialtyRepository specialtyRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final DoctorScheduleRepository scheduleRepository;
    private final MedicineRepository medicineRepository;

    @Override
    @Transactional // Ensures all initial seed data is committed atomically
    public void run(String... args) {
        // Prevent duplicate seeding if data already exists in PostgreSQL
        if(userRepository.count() > 0) {
            log.info("Database already contains data. Skipping DataSeeder.");
            return;
        }

        log.info("Starting initial database seeding for Clinic...");

        // 1. Seed Medical Specialties
        Specialty generalInternal = specialtyRepository.save(Specialty.builder()
                .name("Nội tổng quát")
                .description("Khám và điều trị các bệnh lý nội khoa tổng quát")
                .build());

        Specialty ent = specialtyRepository.save(Specialty.builder()
                .name("Tai Mũi Họng")
                .description("Chuyên khoa khám và điều trị các bệnh về tai, mũi, họng")
                .build());

        // 2. Seed Users (Admin, Receptionist, Doctor, Patient)
        // Note: Plain passwords are used temporarily; will be encrypted with BCrypt whem Spring Security is added
        User adminUser = userRepository.save(User.builder()
                .email("admin@clinic.com")
                .passwordHash("123456")
                .fullName("Quản trị viên hệ thống")
                .phone("0900000001")
                .role(Role.ADMIN)
                .build());

        User receptionistUser = userRepository.save(User.builder()
                .email("reception@clinic.com")
                .passwordHash("123456")
                .fullName("Lễ Tân Minh Anh")
                .phone("0900000002")
                .role(Role.RECEPTIONIST)
                .build());

        User doctorUser = userRepository.save(User.builder()
                .email("doctor.hung@clinic.com")
                .passwordHash("123456")
                .fullName("BS. Nguyễn Văn Hùng")
                .phone("0900000003")
                .role(Role.DOCTOR)
                .build());

        User patientUser = userRepository.save(User.builder()
                .email("patient.lan@gmail.com")
                .passwordHash("123456")
                .fullName("Trần Thị Lan")
                .phone("0900000004")
                .role(Role.PATIENT)
                .build());

        // 3. Seed Doctor profile
        Doctor doctorHung = doctorRepository.save(Doctor.builder()
                .user(doctorUser)
                .specialty(generalInternal)
                .degree("Thạc sĩ, Bác sĩ CKI")
                .experienceYears(10)
                .consultationFee(new BigDecimal("200000.00"))
                .bio("Hơn 10 năm kinh nghiệm khám chữa bệnh Nội tổng quát và Tiêu hoá.")
                .build());

        // 4. Seed Patient profile
        patientRepository.save(Patient.builder()
                        .user(doctorUser)
                        .dateOfBirth(LocalDate.of(1998, 5, 15))
                        .gender("FEMALE")
                        .bloodType("O+")
                        .allergies("Dị ứng hải sản")
                        .address("Quận Ninh Kiều, TP. Cần Thơ")
                        .build());

        // 5. Seed Doctor Schedules (3 time slots for tomorrow)
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        scheduleRepository.saveAll(List.of(
                DoctorSchedule.builder()
                        .doctor(doctorHung)
                        .workDate(tomorrow)
                        .startTime(LocalTime.of(8, 0))
                        .endTime(LocalTime.of(8, 30))
                        .status(ScheduleStatus.AVAILABLE)
                        .build(),
                DoctorSchedule.builder()
                        .doctor(doctorHung)
                        .workDate(tomorrow)
                        .startTime(LocalTime.of(8, 30))
                        .endTime(LocalTime.of(9, 0))
                        .status(ScheduleStatus.AVAILABLE)
                        .build(),
                DoctorSchedule.builder()
                        .doctor(doctorHung)
                        .workDate(tomorrow)
                        .startTime(LocalTime.of(9, 0))
                        .endTime(LocalTime.of(9, 30))
                        .status(ScheduleStatus.AVAILABLE)
                        .build()
        ));

        // 6. Seed Medicines Catalog
        medicineRepository.saveAll(List.of(
                Medicine.builder()
                        .name("Paracetamol 500mg")
                        .unit("Viên")
                        .defaultUsage("Uống 1 viên khi sốt trên 38.5 độ, cách nhau ít nhất 4-6 giờ")
                        .build(),
                Medicine.builder()
                        .name("Omeprazol 20mg")
                        .unit("Viên")
                        .defaultUsage("Uống 1 viên trước bữa ăn sáng 30 phút")
                        .build(),
                Medicine.builder()
                        .name("Vitamin C 500mg")
                        .unit("Viên")
                        .defaultUsage("Uống 1 viên vào buổi sáng sau ăn")
                        .build()
        ));

        log.info("Database seeding completed successfully");
    }
}
