CREATE DATABASE border_security;
USE border_security;
CREATE TABLE Intrusion_Alert (
    alert_id INT PRIMARY KEY AUTO_INCREMENT,
    reading_id INT,
    zone_id INT,
    alert_level VARCHAR(10),
    alert_time DATETIME,
    status VARCHAR(20)
);
INSERT INTO Intrusion_Alert (reading_id, zone_id, alert_level, alert_time, status)
VALUES
(1, 101, 'High', NOW(), 'Open'),
(2, 102, 'Medium', NOW(), 'Investigating'),
(3, 103, 'Low', NOW(), 'Resolved');
SELECT * FROM Intrusion_Alert;
SHOW DATABASES;
USE border_security;
CREATE TABLE System_User (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50),
    password_hash VARCHAR(50),
    role VARCHAR(20),
    last_login DATETIME
);
INSERT INTO System_User (username, password_hash, role)
VALUES ('admin', 'admin123', 'admin');
SELECT * FROM System_User;
USE border_security;
SELECT * FROM Intrusion_Alert;
SHOW TABLES;
CREATE TABLE Officer (
    officer_id INT PRIMARY KEY AUTO_INCREMENT,
    officer_name VARCHAR(50),
    rank VARCHAR(30),
    contact_number VARCHAR(15),
    assigned_zone INT
);
CREATE TABLE Officer (
    officer_id INT PRIMARY KEY AUTO_INCREMENT,
    officer_name VARCHAR(50),
    officer_rank VARCHAR(30),
    contact_number VARCHAR(15),
    assigned_zone INT
);
INSERT INTO Officer (officer_name, officer_rank, contact_number, assigned_zone)
VALUES
('John', 'Inspector', '9999999999', 101),
('Alex', 'Sergeant', '8888888888', 102);
CREATE TABLE Alert_Assignment (
    assignment_id INT PRIMARY KEY AUTO_INCREMENT,
    alert_id INT,
    officer_id INT,
    assigned_time DATETIME,
    response_status VARCHAR(20)
);
SELECT * FROM Alert_Assignment;
INSERT INTO Alert_Assignment (alert_id, officer_id, assigned_time, response_status)
VALUES (1, 1, NOW(), 'Assigned');
SELECT * FROM Alert_Assignment;
SELECT * FROM Intrusion_Alert;
CREATE TABLE Audit_Log (
    log_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    action_performed VARCHAR(100),
    action_time DATETIME,
    ip_address VARCHAR(50)
);
SELECT * FROM Audit_Log;
INSERT INTO Alert_Assignment (alert_id, officer_id, assigned_time, response_status)
VALUES
(2, 2, NOW(), 'In Progress'),
(3, 1, NOW(), 'Completed'),
(1, 2, NOW(), 'Assigned'),
(2, 1, NOW(), 'Completed');
SELECT * FROM Alert_Assignment;
USE border_security;

INSERT INTO Intrusion_Alert (reading_id, zone_id, alert_level, alert_time, status)
VALUES
(1, 101, 'High', NOW(), 'Open'),
(2, 102, 'Medium', NOW(), 'Investigating'),
(3, 103, 'Low', NOW(), 'Resolved'),
(4, 101, 'High', NOW(), 'Investigating'),
(5, 104, 'Medium', NOW(), 'Open'),
(6, 105, 'Low', NOW(), 'Resolved'),
(7, 102, 'High', NOW(), 'Open'),
(8, 103, 'Medium', NOW(), 'Investigating');
SELECT * FROM Intrusion_Alert;
INSERT INTO Intrusion_Alert (reading_id, zone_id, alert_level, alert_time, status)
VALUES
(9, 106, 'High', '2026-03-28 10:15:00', 'Open'),
(10, 107, 'Low', '2026-03-28 11:30:00', 'Resolved');
INSERT INTO Sensor (sensor_type, installation_date, status, zone_id)
VALUES
('Motion', '2026-01-01', 'Active', 101),
('Vibration', '2026-01-05', 'Active', 102),
('Thermal', '2026-01-10', 'Inactive', 103),
('Motion', '2026-02-01', 'Active', 104);
CREATE TABLE Sensor (
    sensor_id INT PRIMARY KEY AUTO_INCREMENT,
    sensor_type VARCHAR(50),
    installation_date DATE,
    status VARCHAR(20),
    zone_id INT
);
INSERT INTO Sensor (sensor_type, installation_date, status, zone_id)
VALUES
('Motion', '2026-01-01', 'Active', 101),
('Vibration', '2026-01-05', 'Active', 102),
('Thermal', '2026-01-10', 'Inactive', 103),
('Motion', '2026-02-01', 'Active', 104),
('Thermal', '2026-02-10', 'Active', 105),
('Motion', '2026-02-15', 'Inactive', 106),
('Vibration', '2026-02-20', 'Active', 107),
('Thermal', '2026-02-25', 'Active', 108);
SELECT * FROM Sensor;
INSERT INTO Intrusion_Alert (reading_id, zone_id, alert_level, alert_time, status)
SELECT reading_id, zone_id, 'High', NOW(), 'Open'
FROM Sensor_Readings
WHERE motion_level > 80 OR vibration_level > 70;
CREATE TABLE Sensor_Readings (
    reading_id INT PRIMARY KEY AUTO_INCREMENT,
    sensor_id INT,
    zone_id INT,
    motion_level INT,
    vibration_level INT,
    temperature FLOAT,
    recorded_time DATETIME,
    data_hash VARCHAR(100)
);
INSERT INTO Sensor_Readings (sensor_id, zone_id, motion_level, vibration_level, temperature, recorded_time, data_hash)
VALUES
(1, 101, 85, 60, 30.5, NOW(), 'abc'),
(2, 102, 40, 75, 28.2, NOW(), 'def'),
(3, 103, 20, 30, 26.1, NOW(), 'ghi'),
(4, 104, 90, 80, 35.0, NOW(), 'jkl');INSERT INTO Intrusion_Alert (reading_id, zone_id, alert_level, alert_time, status)
SELECT reading_id, zone_id, 'High', NOW(), 'Open'
FROM Sensor_Readings
WHERE motion_level > 80 OR vibration_level > 70;
SELECT * FROM Sensor_Readings;
SELECT * FROM Intrusion_Alert;
INSERT INTO Sensor_Readings (sensor_id, zone_id, motion_level, vibration_level, temperature, recorded_time, data_hash)
VALUES
(1, 101, 85, 60, 30.5, NOW(), 'abc'),
(2, 102, 40, 75, 28.2, NOW(), 'def'),
(3, 103, 20, 30, 26.1, NOW(), 'ghi'),
(4, 104, 90, 80, 35.0, NOW(), 'jkl'),
(5, 105, 50, 40, 27.5, NOW(), 'mno');
SELECT zone_id, COUNT(*) 
FROM Intrusion_Alert 
GROUP BY zone_id 
ORDER BY COUNT(*) DESC 
LIMIT 1;
INSERT INTO Intrusion_Alert (zone_id, alert_level, alert_time, status)
VALUES
(101, 'High', NOW(), 'Open'),
(101, 'Medium', NOW(), 'Resolved'),
(101, 'Low', NOW(), 'Open');
SELECT * FROM Intrusion_Alert;
commit;
CREATE TABLE Sensor_Readings (
    sensor_id INT,
    zone_id INT,
    motion_level INT,
    vibration_level INT,
    temperature DOUBLE
);
USE border_security;
SELECT COUNT(*) FROM Sensor_Readings;
SELECT * FROM Sensor_Readings LIMIT 30;
USE border_security;
INSERT INTO Sensor_Readings
(sensor_id, zone_id, motion_level, vibration_level, temperature, recorded_time, data_hash)
VALUES
(1, 101, 95, 85, 32.5, NOW(), 'abc123');
INSERT INTO Sensor_Readings
(sensor_id, zone_id, motion_level, vibration_level, temperature, recorded_time, data_hash)
VALUES
(2, 999, 99, 99, 35.0, NOW(), 'secure');
USE border_security;

SELECT user_id, username, role FROM System_User;
INSERT INTO System_User (username, password_hash, role)
VALUES
('admin1', '1234', 'Admin'),
('officer1', '1234', 'Officer'),
('commander1', '1234', 'Commander');
show tables;
USE border_security;
show tables;

