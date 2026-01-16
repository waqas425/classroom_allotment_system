# One-Click Classroom Allotment System

## Prerequisites
1.  **Java JDK 8 or higher**
2.  **Maven** (for building/running)
3.  **MySQL Server** (running on localhost:3306)

## Setup Instructions

### 1. Database Setup
1.  Open your MySQL Client (Workbench, Command Line, etc.).
2.  Run the script located at `src/main/resources/schema.sql`.
    ```sql
    CREATE DATABASE IF NOT EXISTS examdb;
    USE examdb;
    -- (It creates students and rooms tables)
    ```
3.  **Configure Credentials**:
    - Open `src/main/resources/db.properties`.
    - Update `db.user` and `db.password` if your local MySQL settings are different from `root`/`password`.

### 2. Build the Project
Open a terminal in the project folder (`ClassroomAllotmentSystem`) and run:
```bash
mvn clean package
```
This downloads dependencies (MySQL, Apache POI, iText) and builds the JAR.

### 3. Run the Application
You can run it using Maven:
```bash
mvn exec:java -Dexec.mainClass="com.classroom.Main"
```
Or run the generated JAR (inside `target/`):
```bash
java -jar target/ClassroomAllotmentSystem-1.0-SNAPSHOT.jar
```

## Usage Guide
1.  **Login**: Use `admin` / `admin123`.
2.  **Upload Data**:
    - Click **Upload Students**: Select an Excel file (`.xlsx`) with columns: `USN | Name | Branch | Semester`.
    - Click **Upload Rooms**: Select an Excel file (`.xlsx`) with columns: `RoomNo | Capacity`.
3.  **Allocate**: Click **Allocate Seats (ONE CLICK)**.
4.  **View**: The table updates to show which room each student is assigned to.
5.  **Report**: Click **Generate PDF Report** to save the generic list.

## Excel Formats
**students.xlsx**:
First row is header.
- Col 0: USN (String)
- Col 1: Name (String)
- Col 2: Branch (String)
- Col 3: Semester (Numeric)

**rooms.xlsx**:
First row is header.

## Folder Structure
```
ClassroomAllotmentSystem/
├── pom.xml                   # Maven dependencies and build config
├── README.md                 # Instructions
├── src/
│   ├── main/
│   │   ├── java/com/classroom/
│   │   │   ├── Main.java             # Entry Point
│   │   │   ├── database/             # JDBC & DAO
│   │   │   │   ├── DatabaseConnection.java
│   │   │   │   ├── StudentDAO.java
│   │   │   │   └── RoomDAO.java
│   │   │   ├── model/                # Data Classes
│   │   │   │   ├── Student.java
│   │   │   │   └── Room.java
│   │   │   ├── service/              # Business Logic
│   │   │   │   ├── ExcelService.java
│   │   │   │   ├── PDFService.java
│   │   │   │   └── SeatingService.java
│   │   │   └── ui/                   # Swing GUI
│   │   │       ├── LoginFrame.java
│   │   │       └── DashboardFrame.java
│   │   └── resources/
│   │       ├── db.properties         # DB Config
│   │       └── schema.sql            # SQL Script
```

## How to Run in VS Code

### 1. Extensions
Ensure you have the **"Extension Pack for Java"** by Microsoft installed.

### 2. Open Project
1.  Open VS Code.
2.  Go to **File > Open Folder**.
3.  Select the `ClassroomAllotmentSystem` folder.
4.  VS Code will detect `pom.xml` and import Maven dependencies automatically. Wait for the "Java Projects" view to load in the sidebar.

### 3. Run
1.  Open `src/main/java/com/classroom/Main.java`.
2.  You will see a **Run | Debug** button appear above the `public static void main` line.
3.  Click **Run**.

