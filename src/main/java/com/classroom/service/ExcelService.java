package com.classroom.service;

import com.classroom.model.Room;
import com.classroom.model.Student;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ExcelService {

    public List<Student> readStudents(File file) throws IOException {
        List<Student> students = new ArrayList<>();
        try (FileInputStream fis = new FileInputStream(file);
             Workbook workbook = new XSSFWorkbook(fis)) {
            
            Sheet sheet = workbook.getSheetAt(0);
            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue; // Skip header

                // Assuming columns: USN | Name | Branch | Semester
                // Adjust cell index if needed based on exact format. 
                // Handling varying cell types (Numeric/String) safely.

                String usn = getCellValueAsString(row.getCell(0));
                String name = getCellValueAsString(row.getCell(1));
                String branch = getCellValueAsString(row.getCell(2));
                int semester = 0;
                try {
                     semester = (int) row.getCell(3).getNumericCellValue();
                } catch (Exception e) {
                     try {
                        semester = Integer.parseInt(getCellValueAsString(row.getCell(3)));
                     } catch (NumberFormatException nfe) {
                        semester = 0;
                     }
                }

                if (usn != null && !usn.isEmpty()) {
                    students.add(new Student(usn, name, branch, semester));
                }
            }
        }
        return students;
    }

    public List<Room> readRooms(File file) throws IOException {
        List<Room> rooms = new ArrayList<>();
        try (FileInputStream fis = new FileInputStream(file);
             Workbook workbook = new XSSFWorkbook(fis)) {
            
            Sheet sheet = workbook.getSheetAt(0);
            for (Row row : sheet) {
                if (row.getRowNum() == 0) continue; // Skip header

                // Columns: RoomNo | Capacity
                String roomNo = getCellValueAsString(row.getCell(0));
                int capacity = 0;
                try {
                    capacity = (int) row.getCell(1).getNumericCellValue();
                } catch (Exception e) {
                    try {
                        capacity = Integer.parseInt(getCellValueAsString(row.getCell(1)));
                    } catch (NumberFormatException nfe) {
                        capacity = 0;
                    }
                }

                if (roomNo != null && !roomNo.isEmpty()) {
                    rooms.add(new Room(roomNo, capacity));
                }
            }
        }
        return rooms;
    }

    private String getCellValueAsString(Cell cell) {
        if (cell == null) return "";
        switch (cell.getCellType()) {
            case STRING: return cell.getStringCellValue();
            case NUMERIC: return String.valueOf((int)cell.getNumericCellValue()); // integer mostly
            case BOOLEAN: return String.valueOf(cell.getBooleanCellValue());
            default: return "";
        }
    }
}
