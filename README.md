# Cyber-Secure-Border-Surveillance-and-Intrusion-Detection-System-
Cyber-Secure Border Surveillance and Intrusion Detection System is a Java Swing and MySQL-based desktop application that monitors sensor data, detects intrusions, manages alerts, assigns officers, and generates reports. It features role-based access, audit logs, data integrity checks, and real-time surveillance analytics.


# 🛡️ Cyber-Secure Border Surveillance and Intrusion Detection System

A **Java Swing** and **MySQL** based desktop application developed to automate border surveillance by monitoring sensor data, detecting intrusions, managing alerts, assigning officers, and generating analytical reports. The project demonstrates the practical application of **Database Management System (DBMS)** concepts in a real-world security scenario.

---

## 📖 Overview

Traditional border monitoring relies heavily on manual surveillance, making it difficult to detect threats quickly and maintain centralized records. This project provides a secure and efficient solution by integrating sensor-based monitoring with a relational database.

The system analyzes sensor readings, identifies suspicious activities based on predefined thresholds, generates intrusion alerts, assigns officers, tracks alert status, and maintains audit logs for enhanced security.

---

## ✨ Features

- 🔐 User Authentication
- 👥 Role-Based Access Control (Admin, Officer, Commander)
- 📊 Interactive Dashboard
- 📡 Sensor Management
- 📈 Live Sensor Readings
- 🚨 Intrusion Detection
- 🔔 Popup & Sound Notifications
- 🎨 Color-Coded Alert Levels
- 👮 Officer Assignment
- 📌 Alert Status Tracking
- 🔍 Search & Filter Alerts
- 📜 Audit Log System
- 🛡️ Data Integrity Verification
- 📍 Zone Monitoring
- 📑 Reports & Analytics
- 📅 Time-Based Alert Filtering
- 🔄 Refresh Sensor Readings
- 📂 CSV Dataset Integration

---

## 🏗️ System Architecture

```
User
   │
   ▼
Java Swing GUI
   │
   ▼
Business Logic (Java)
   │
   ▼
JDBC
   │
   ▼
MySQL Database
```

---

## 🗄️ Database Tables

- System_User
- Sensor
- Sensor_Readings
- Intrusion_Alert
- Officer
- Alert_Assignment
- Audit_Log

---

## 🛠️ Technologies Used

| Technology | Purpose |
|------------|---------|
| Java | Programming Language |
| Java Swing | Desktop GUI |
| MySQL | Database |
| JDBC | Database Connectivity |
| MySQL Workbench | Database Management |
| NetBeans IDE | Development Environment |
| CSV Dataset | Sensor Data Simulation |

---

## 🚀 Modules

### Authentication
- User Login
- Role-Based Access
- Audit Logging

### Dashboard
- Total Alerts
- High Alerts
- Resolved Alerts
- Total Officers

### Sensor Management
- View Sensors
- Live Sensor Readings
- Refresh Readings

### Intrusion Management
- Detect Suspicious Activities
- Generate Alerts
- Alert Notifications
- Alert Status Updates

### Officer Management
- Assign Officers
- View Assignments

### Reports
- Total Alerts
- High Alerts
- Resolved Alerts
- Most Active Zones

---

## 📂 Project Structure

```
BorderSecuritySystem
│
├── LoginPage.java
├── Dashboard.java
├── AlertsPage.java
├── SensorsPage.java
├── SensorReadingsPage.java
├── AssignOfficerPage.java
├── ViewAssignmentsPage.java
├── UpdateStatusPage.java
├── SearchAlertsPage.java
├── ReportsPage.java
├── ZoneMonitoringPage.java
├── AuditLogger.java
├── DataLoader.java
│
├── sensor_data_1000.csv
├── alarm.wav
│
└── README.md
```

---

## 📊 Dataset

The project uses a CSV dataset containing simulated sensor readings.

Parameters include:

- Sensor ID
- Zone ID
- Motion Level
- Vibration Level
- Temperature

The dataset is imported into MySQL using **DataLoader.java**.

---

## ⚙️ Installation

1. Clone the repository

```bash
git clone https://github.com/spoorthi640/BorderSecuritySystem.git
```

2. Open the project in **NetBeans IDE**

3. Create the MySQL database:

```sql
CREATE DATABASE border_security;
```

4. Import the SQL tables.

5. Update your MySQL username and password inside the Java files.

6. Place:

- `sensor_data_1000.csv`
- `alarm.wav`

inside:

```
src/main/resources/
```

7. Run the project.

---

## 🔒 Security Features

- User Authentication
- Role-Based Authorization
- Audit Logs
- Data Integrity Verification
- Secure Database Operations using Prepared Statements

---

## 📈 Future Enhancements

- IoT Sensor Integration
- AI-Based Threat Detection
- CCTV Integration
- Drone Surveillance
- GPS Tracking
- Cloud Deployment
- Mobile Notifications
- Advanced Analytics Dashboard

---

## 👨‍💻 Author

**Gopidi Spoorthi**

---

## 📄 License

This project is developed for educational and academic purposes.
