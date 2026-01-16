package com.classroom.service;

import com.classroom.database.StudentDAO;
import com.classroom.model.Student;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.UnitValue;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PDFService {

    private StudentDAO studentDAO = new StudentDAO();

    public void generateSeatingReport(String destPath) throws IOException {
        List<Student> students = studentDAO.getAllStudents();
        
        // Group by Room
        Map<String, List<Student>> studentsByRoom = students.stream()
                .filter(s -> s.getRoomNo() != null)
                .collect(Collectors.groupingBy(Student::getRoomNo));

        PdfWriter writer = new PdfWriter(new File(destPath));
        PdfDocument pdf = new PdfDocument(writer);
        Document document = new Document(pdf);

        document.add(new Paragraph("Classroom Seating Arrangement Report").setFontSize(18).setBold());

        for (String roomNo : studentsByRoom.keySet()) {
            document.add(new Paragraph("\nRoom: " + roomNo).setFontSize(14).setBold());

            Table table = new Table(UnitValue.createPercentArray(new float[]{30, 40, 30}));
            table.setWidth(UnitValue.createPercentValue(100));

            table.addHeaderCell("USN");
            table.addHeaderCell("Name");
            table.addHeaderCell("Branch");

            List<Student> roomStudents = studentsByRoom.get(roomNo);
            for (Student s : roomStudents) {
                table.addCell(s.getUsn());
                table.addCell(s.getName());
                table.addCell(s.getBranch());
            }

            document.add(table);
        }

        document.close();
    }
}
