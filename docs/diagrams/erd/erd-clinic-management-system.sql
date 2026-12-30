CREATE TABLE "users" (
  "id" bigserial PRIMARY KEY,
  "email" varchar(100) UNIQUE NOT NULL,
  "password_hash" varchar(255) NOT NULL,
  "full_name" varchar(100) NOT NULL,
  "phone" varchar(15) UNIQUE NOT NULL,
  "avatar_url" text,
  "role" varchar(20) NOT NULL,
  "is_active" boolean DEFAULT true,
  "created_at" timestamp DEFAULT (now())
);

CREATE TABLE "patients" (
  "id" bigserial PRIMARY KEY,
  "user_id" bigint UNIQUE NOT NULL,
  "date_of_birth" date,
  "gender" varchar(10),
  "blood_type" varchar(5),
  "allergies" text,
  "address" text
);

CREATE TABLE "specialties" (
  "id" serial PRIMARY KEY,
  "name" varchar(100) UNIQUE NOT NULL,
  "description" text,
  "icon_url" text
);

CREATE TABLE "doctors" (
  "id" bigserial PRIMARY KEY,
  "user_id" bigint UNIQUE NOT NULL,
  "specialty_id" int NOT NULL,
  "degree" varchar(50),
  "experience_years" int DEFAULT 0,
  "consultation_fee" decimal(12,2) NOT NULL,
  "bio" text
);

CREATE TABLE "doctor_schedules" (
  "id" bigserial PRIMARY KEY,
  "doctor_id" bigint NOT NULL,
  "work_date" date NOT NULL,
  "start_time" time NOT NULL,
  "end_time" time NOT NULL,
  "status" varchar(20) DEFAULT 'AVAILABLE'
);

CREATE TABLE "appointments" (
  "id" bigserial PRIMARY KEY,
  "appointment_code" varchar(20) UNIQUE NOT NULL,
  "patient_id" bigint NOT NULL,
  "doctor_id" bigint NOT NULL,
  "schedule_id" bigint UNIQUE NOT NULL,
  "symptoms" text,
  "status" varchar(20) DEFAULT 'PENDING',
  "payment_status" varchar(20) DEFAULT 'UNPAID',
  "fee_amount" decimal(12,2) NOT NULL,
  "create_at" timestamp DEFAULT (now())
);

CREATE TABLE "medical_records" (
  "id" bigserial PRIMARY KEY,
  "appointment_id" bigint UNIQUE NOT NULL,
  "diagnosis" text NOT NULL,
  "doctor_notes" text,
  "re_examination_date" date,
  "created_at" timestamp DEFAULT (now())
);

CREATE TABLE "medicines" (
  "id" serial PRIMARY KEY,
  "name" varchar(150) UNIQUE NOT NULL,
  "unit" varchar(30) NOT NULL,
  "default_usage" text,
  "is_active" boolean DEFAULT true
);

CREATE TABLE "prescriptions" (
  "id" bigserial PRIMARY KEY,
  "medical_record_id" bigint NOT NULL,
  "medicine_id" int NOT NULL,
  "quantity" int NOT NULL,
  "dosage_instruction" varchar(255) NOT NULL
);

CREATE TABLE "payments" (
  "id" bigserial PRIMARY KEY,
  "appointment_id" bigint NOT NULL,
  "amount" decimal(12,2) NOT NULL,
  "payment_method" varchar(30),
  "transaction_ref" varchar(100),
  "paid_at" timestamp DEFAULT (now())
);

CREATE UNIQUE INDEX ON "doctor_schedules" ("doctor_id", "work_date", "start_time");

COMMENT ON COLUMN "users"."role" IS 'PATIENT, DOCTOR, RECEPTIONIST, ADMIN';

COMMENT ON COLUMN "patients"."gender" IS 'MALE, FEMALE, OTHER';

COMMENT ON COLUMN "patients"."allergies" IS 'Tiền sử dị ứng thuốc';

COMMENT ON COLUMN "doctors"."degree" IS 'Thạc sĩ, Tiến sĩ, CK1, CK2';

COMMENT ON COLUMN "doctors"."consultation_fee" IS 'Gía khám mặc định';

COMMENT ON COLUMN "doctor_schedules"."status" IS 'AVAILABLE, BOOKED, LOCKED';

COMMENT ON COLUMN "appointments"."appointment_code" IS 'Mã dùng sinh QR Check-in';

COMMENT ON COLUMN "appointments"."symptoms" IS 'Triệu chứng ban đầu bệnh nhân nhập';

COMMENT ON COLUMN "appointments"."status" IS 'PENDING, CONFIRMED, CHECKED_IN, COMPLETED, CANCELLED';

COMMENT ON COLUMN "appointments"."payment_status" IS 'UNPAID, PAID, REFUNDED';

COMMENT ON COLUMN "medical_records"."diagnosis" IS 'Chẩn đoán bệnh';

COMMENT ON COLUMN "medical_records"."doctor_notes" IS 'Lời dặn dò của bác sĩ';

COMMENT ON COLUMN "medical_records"."re_examination_date" IS 'Ngày hẹn tái khám (nếu có)';

COMMENT ON COLUMN "medicines"."unit" IS 'Viên, Vỉ, Hộp, Chai';

COMMENT ON COLUMN "medicines"."default_usage" IS 'Hướng dẫn sử dụng mặc định';

COMMENT ON COLUMN "prescriptions"."dosage_instruction" IS 'VD: Sáng 1 viên, Chiều 1 viên sau ăn';

COMMENT ON COLUMN "payments"."payment_method" IS 'VIETQR, CASH_AT_COUNTER';

COMMENT ON COLUMN "payments"."transaction_ref" IS 'Mã giao dịch ngân hàng giả lập';

ALTER TABLE "patients" ADD FOREIGN KEY ("user_id") REFERENCES "users" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "doctors" ADD FOREIGN KEY ("user_id") REFERENCES "users" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "doctors" ADD FOREIGN KEY ("specialty_id") REFERENCES "specialties" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "doctor_schedules" ADD FOREIGN KEY ("doctor_id") REFERENCES "doctors" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "appointments" ADD FOREIGN KEY ("patient_id") REFERENCES "patients" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "appointments" ADD FOREIGN KEY ("doctor_id") REFERENCES "doctors" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "appointments" ADD FOREIGN KEY ("schedule_id") REFERENCES "doctor_schedules" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "medical_records" ADD FOREIGN KEY ("appointment_id") REFERENCES "appointments" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "prescriptions" ADD FOREIGN KEY ("medical_record_id") REFERENCES "medical_records" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "prescriptions" ADD FOREIGN KEY ("medicine_id") REFERENCES "medicines" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "payments" ADD FOREIGN KEY ("appointment_id") REFERENCES "appointments" ("id") DEFERRABLE INITIALLY IMMEDIATE;
