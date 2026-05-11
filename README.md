# TimeTable Management System

A robust, web-based Automated Timetable Management System built with **Spring Boot**, **Thymeleaf**, and **Oracle Database 21c XE**.

This system allows schools to efficiently manage their schedules by avoiding conflicts. It features a Smart Conflict Detection system that prevents double-booking of teachers and rooms, and provides multiple perspective views (Section, Teacher, Room) for better schedule visualization.

## ✨ Features
- **Smart Conflict Detection:** Automatically detects and prevents double-booking of Teachers, Rooms, and Sections.
- **Multiple Perspective Views:** View schedules by Section, by Teacher, or by Room.
- **Modern UI:** Clean, responsive, dark-themed dashboard built with Vanilla CSS and Font Awesome.
- **Print Ready:** Dedicated print-friendly CSS that removes navigation elements and preserves colors for easy PDF export.
- **Full CRUD Management:** Easily manage Subjects, Teachers, Rooms, and Sections.

---

## 🛠️ Prerequisites
Before you run this project, make sure you have the following installed:
1. **Java Development Kit (JDK) 17** or higher.
2. **Maven 3.8+** (for building the project).
3. **Oracle Database 21c Express Edition (XE)**.

---

## 🗄️ Database Setup (Oracle 21c XE)

By default, the application is configured to connect to an Oracle Database. You need to create a dedicated user and grant the necessary permissions.

1. Open your terminal or command prompt and log into your Oracle Database as the `SYS` user:
   ```bash
   sqlplus sys as sysdba
   # Enter your SYS password when prompted
   ```

2. Switch your session to the pluggable database (`XEPDB1`):
   ```sql
   ALTER SESSION SET CONTAINER = XEPDB1;
   ```

3. Create the database user (`timetable`) and assign a password (`Oracle123`):
   ```sql
   CREATE USER timetable IDENTIFIED BY Oracle123;
   ```

4. Grant the required privileges to the user so Spring Boot (Hibernate) can automatically create the tables:
   ```sql
   GRANT CONNECT, RESOURCE TO timetable;
   GRANT UNLIMITED TABLESPACE TO timetable;
   ```

5. Type `exit` to leave SQL*Plus.

---

## ⚙️ Application Configuration

If your Oracle Database is running on a different IP address or port, update the `application.properties` file located at `src/main/resources/application.properties`:

```properties
# Example for a remote/LXC container Oracle DB
spring.datasource.url=jdbc:oracle:thin:@//192.168.100.9:1539/XEPDB1
spring.datasource.username=timetable
spring.datasource.password=Oracle123
```
*(Note: Change `192.168.100.9:1539` to `localhost:1521` if you installed Oracle DB locally on your Windows machine).*

---

## 🚀 How to Run the Application

1. Clone the repository:
   ```bash
   git clone https://github.com/yourusername/timetable-system.git
   cd timetable-system
   ```

2. Build and run the application using Maven:
   ```bash
   mvn spring-boot:run
   ```

3. Open your web browser and navigate to:
   ```
   http://localhost:8080
   ```

---

## 📚 Initial Data Seeding
The application is set to `create-drop` or `update` for Hibernate DDL. When you run it for the first time, it will generate empty tables. 

To populate the system, navigate to the **Manage** section in the sidebar and add your entries in the following order:
1. **Rooms**
2. **Teachers**
3. **Sections**
4. **Subjects**
5. Finally, go to the **Timetable** to start plotting the schedules!
