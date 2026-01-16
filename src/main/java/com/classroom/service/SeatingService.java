package com.classroom.service;

import com.classroom.database.RoomDAO;
import com.classroom.database.StudentDAO;
import com.classroom.model.Room;
import com.classroom.model.Student;

import java.util.List;

public class SeatingService {

    private StudentDAO studentDAO = new StudentDAO();
    private RoomDAO roomDAO = new RoomDAO();

    public void allocateSeats() {
        List<Student> students = studentDAO.getAllStudents();
        List<Room> rooms = roomDAO.getAllRooms();

        // Clear previous allocation (optional logic, but good primarily)
        // Here we just overwrite.

        int studentIndex = 0;
        int totalStudents = students.size();

        for (Room room : rooms) {
            int capacity = room.getCapacity();
            int currentCount = 0;

            while (currentCount < capacity && studentIndex < totalStudents) {
                Student student = students.get(studentIndex);
                
                // Assign room
                student.setRoomNo(room.getRoomNo());
                studentDAO.updateStudentRoom(student.getUsn(), room.getRoomNo());

                studentIndex++;
                currentCount++;
            }

            if (studentIndex >= totalStudents) {
                break; // All students allocated
            }
        }
    }
}
