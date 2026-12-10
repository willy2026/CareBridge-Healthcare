-- Data Initialization for CareBridge Hospital Management System

-- Insert Admin User
INSERT INTO users (id, username, email, password, first_name, last_name, phone_number, role, active, created_at, updated_at)
VALUES ('1', 'admin', 'admin@carebridge.com', '$2a$10$XQnAZ3D/4OZCKf.zJ9f8Fu7MXCfzIBlMzO7W3n.6tO7xyiHPDfW0m', 'Admin', 'User', '+254712345678', 'ADMIN', true, NOW(), NOW());

-- Insert Doctor User
INSERT INTO users (id, username, email, password, first_name, last_name, phone_number, role, active, created_at, updated_at)
VALUES ('2', 'doctor1', 'doctor1@carebridge.com', '$2a$10$XQnAZ3D/4OZCKf.zJ9f8Fu7MXCfzIBlMzO7W3n.6tO7xyiHPDfW0m', 'John', 'Doe', '+254712345679', 'DOCTOR', true, NOW(), NOW());

-- Insert Nurse User
INSERT INTO users (id, username, email, password, first_name, last_name, phone_number, role, active, created_at, updated_at)
VALUES ('3', 'nurse1', 'nurse1@carebridge.com', '$2a$10$XQnAZ3D/4OZCKf.zJ9f8Fu7MXCfzIBlMzO7W3n.6tO7xyiHPDfW0m', 'Jane', 'Smith', '+254712345680', 'NURSE', true, NOW(), NOW());

-- Insert Pharmacist User
INSERT INTO users (id, username, email, password, first_name, last_name, phone_number, role, active, created_at, updated_at)
VALUES ('4', 'pharmacist1', 'pharmacist1@carebridge.com', '$2a$10$XQnAZ3D/4OZCKf.zJ9f8Fu7MXCfzIBlMzO7W3n.6tO7xyiHPDfW0m', 'Michael', 'Johnson', '+254712345681', 'PHARMACIST', true, NOW(), NOW());

-- Insert Lab Technician User
INSERT INTO users (id, username, email, password, first_name, last_name, phone_number, role, active, created_at, updated_at)
VALUES ('5', 'labtech1', 'labtech1@carebridge.com', '$2a$10$XQnAZ3D/4OZCKf.zJ9f8Fu7MXCfzIBlMzO7W3n.6tO7xyiHPDfW0m', 'Sarah', 'Williams', '+254712345682', 'LAB_TECHNICIAN', true, NOW(), NOW());

-- Insert Departments
INSERT INTO departments (id, name, description, head_of_department, status, created_at, updated_at)
VALUES ('1', 'General Medicine', 'General medical care and treatment', 'Dr. John Doe', 'ACTIVE', NOW(), NOW());

INSERT INTO departments (id, name, description, head_of_department, status, created_at, updated_at)
VALUES ('2', 'Cardiology', 'Heart and cardiovascular treatment', 'Dr. Jane Smith', 'ACTIVE', NOW(), NOW());

INSERT INTO departments (id, name, description, head_of_department, status, created_at, updated_at)
VALUES ('3', 'Pediatrics', 'Child health and medical care', 'Dr. Michael Johnson', 'ACTIVE', NOW(), NOW());

INSERT INTO departments (id, name, description, head_of_department, status, created_at, updated_at)
VALUES ('4', 'Surgery', 'Surgical procedures and operations', 'Dr. Sarah Williams', 'ACTIVE', NOW(), NOW());

INSERT INTO departments (id, name, description, head_of_department, status, created_at, updated_at)
VALUES ('5', 'Laboratory', 'Medical testing and diagnostics', 'Dr. Robert Brown', 'ACTIVE', NOW(), NOW());

INSERT INTO departments (id, name, description, head_of_department, status, created_at, updated_at)
VALUES ('6', 'Pharmacy', 'Medication management and dispensing', 'Mr. David Lee', 'ACTIVE', NOW(), NOW());

-- Insert Staff
INSERT INTO staff (id, first_name, last_name, employee_id, email, phone_number, department_id, position, qualifications, license_number, status, created_at, updated_at)
VALUES ('1', 'John', 'Doe', 'EMP001', 'john.doe@carebridge.com', '+254712345679', '1', 'DOCTOR', 'MD, MPH', 'LIC001', 'ACTIVE', NOW(), NOW());

INSERT INTO staff (id, first_name, last_name, employee_id, email, phone_number, department_id, position, qualifications, license_number, status, created_at, updated_at)
VALUES ('2', 'Jane', 'Smith', 'EMP002', 'jane.smith@carebridge.com', '+254712345680', '2', 'SPECIALIST', 'MD, Cardiology', 'LIC002', 'ACTIVE', NOW(), NOW());

INSERT INTO staff (id, first_name, last_name, employee_id, email, phone_number, department_id, position, qualifications, license_number, status, created_at, updated_at)
VALUES ('3', 'Michael', 'Johnson', 'EMP003', 'michael.johnson@carebridge.com', '+254712345681', '3', 'DOCTOR', 'MD, Pediatrics', 'LIC003', 'ACTIVE', NOW(), NOW());

INSERT INTO staff (id, first_name, last_name, employee_id, email, phone_number, department_id, position, qualifications, license_number, status, created_at, updated_at)
VALUES ('4', 'Sarah', 'Williams', 'EMP004', 'sarah.williams@carebridge.com', '+254712345682', '4', 'SURGEON', 'MD, Surgery', 'LIC004', 'ACTIVE', NOW(), NOW());

INSERT INTO staff (id, first_name, last_name, employee_id, email, phone_number, department_id, position, qualifications, license_number, status, created_at, updated_at)
VALUES ('5', 'Alice', 'Brown', 'EMP005', 'alice.brown@carebridge.com', '+254712345683', '1', 'NURSE', 'BSN, RN', 'LIC005', 'ACTIVE', NOW(), NOW());

INSERT INTO staff (id, first_name, last_name, employee_id, email, phone_number, department_id, position, qualifications, license_number, status, created_at, updated_at)
VALUES ('6', 'Robert', 'Davis', 'EMP006', 'robert.davis@carebridge.com', '+254712345684', '5', 'TECHNICIAN', 'Diploma in Lab Science', 'LIC006', 'ACTIVE', NOW(), NOW());

-- Insert Sample Patients
INSERT INTO patients (id, first_name, last_name, email, phone_number, date_of_birth, gender, address, emergency_contact, medical_history, allergies, status, created_at, updated_at)
VALUES ('1', 'James', 'Patient', 'james.patient@email.com', '+254712345700', '1980-05-15', 'MALE', '123 Main St, Nairobi', 'Mary Patient +254712345701', 'Hypertension, Diabetes', 'Penicillin', 'ACTIVE', NOW(), NOW());

INSERT INTO patients (id, first_name, last_name, email, phone_number, date_of_birth, gender, address, emergency_contact, medical_history, allergies, status, created_at, updated_at)
VALUES ('2', 'Mary', 'Johnson', 'mary.johnson@email.com', '+254712345702', '1990-08-20', 'FEMALE', '456 Oak Ave, Nairobi', 'John Johnson +254712345703', 'Asthma', 'Aspirin', 'ACTIVE', NOW(), NOW());

INSERT INTO patients (id, first_name, last_name, email, phone_number, date_of_birth, gender, address, emergency_contact, medical_history, allergies, status, created_at, updated_at)
VALUES ('3', 'Peter', 'Williams', 'peter.williams@email.com', '+254712345704', '1975-03-10', 'MALE', '789 Elm St, Nairobi', 'Susan Williams +254712345705', 'Heart Disease', 'NSAIDs', 'ACTIVE', NOW(), NOW());

-- Insert Pharmacy Items
INSERT INTO pharmacy (id, medicine_name, description, medicine_dosage, quantity, reorder_level, price, supplier, expiry_date, status, created_at, updated_at)
VALUES ('1', 'Paracetamol', 'Pain reliever and fever reducer', '500mg', 500, 100, 5.99, 'Health Supplies Ltd', '2026-12-31', 'AVAILABLE', NOW(), NOW());

INSERT INTO pharmacy (id, medicine_name, description, medicine_dosage, quantity, reorder_level, price, supplier, expiry_date, status, created_at, updated_at)
VALUES ('2', 'Ibuprofen', 'Anti-inflammatory pain reliever', '400mg', 300, 75, 8.99, 'Health Supplies Ltd', '2026-12-31', 'AVAILABLE', NOW(), NOW());

INSERT INTO pharmacy (id, medicine_name, description, medicine_dosage, quantity, reorder_level, price, supplier, expiry_date, status, created_at, updated_at)
VALUES ('3', 'Amoxicillin', 'Antibiotic', '500mg', 200, 50, 12.99, 'Pharma Corp', '2025-12-31', 'AVAILABLE', NOW(), NOW());

INSERT INTO pharmacy (id, medicine_name, description, medicine_dosage, quantity, reorder_level, price, supplier, expiry_date, status, created_at, updated_at)
VALUES ('4', 'Aspirin', 'Blood thinner and pain reliever', '100mg', 400, 100, 4.99, 'Health Supplies Ltd', '2026-12-31', 'AVAILABLE', NOW(), NOW());

INSERT INTO pharmacy (id, medicine_name, description, medicine_dosage, quantity, reorder_level, price, supplier, expiry_date, status, created_at, updated_at)
VALUES ('5', 'Metformin', 'Diabetes management', '500mg', 50, 100, 15.99, 'Pharma Corp', '2025-12-31', 'AVAILABLE', NOW(), NOW());
