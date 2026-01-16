CREATE DATABASE IF NOT EXISTS examdb;
USE examdb;

CREATE TABLE IF NOT EXISTS rooms (
    room_no VARCHAR(50) PRIMARY KEY,
    capacity INT NOT NULL
);

CREATE TABLE IF NOT EXISTS students (
    usn VARCHAR(50) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    branch VARCHAR(100),
    semester INT,
    room_no VARCHAR(50),
    FOREIGN KEY (room_no) REFERENCES rooms(room_no) ON DELETE SET NULL
);
