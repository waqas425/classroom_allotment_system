package com.classroom.ui;

import com.classroom.database.RoomDAO;
import com.classroom.database.StudentDAO;
import com.classroom.model.Room;
import com.classroom.model.Student;
import com.classroom.service.ExcelService;
import com.classroom.service.PDFService;
import com.classroom.service.SeatingService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.util.List;

public class DashboardFrame extends JFrame {

    private ExcelService excelService = new ExcelService();
    private SeatingService seatingService = new SeatingService();
    private PDFService pdfService = new PDFService();
    private StudentDAO studentDAO = new StudentDAO();
    private RoomDAO roomDAO = new RoomDAO();

    private JTable table;
    private DefaultTableModel tableModel;

    public DashboardFrame() {
        setTitle("Dashboard - Classroom Allotment System");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initUI();
        refreshTable();
    }

    private void initUI() {
        // Layout
        setLayout(new BorderLayout());

        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(70, 130, 180));
        JLabel title = new JLabel("Classroom Allotment System");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headerPanel.add(title);
        add(headerPanel, BorderLayout.NORTH);

        // Sidebar / Buttons Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(6, 1, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JButton uploadStudentBtn = createStyledButton("Upload Students (Excel)");
        JButton uploadRoomBtn = createStyledButton("Upload Rooms (Excel)");
        JButton allocateBtn = createStyledButton("Allocate Seats (ONE CLICK)");
        allocateBtn.setBackground(new Color(60, 179, 113)); // Medium Sea Green
        JButton pdfBtn = createStyledButton("Generate PDF Report");
        JButton viewBtn = createStyledButton("Reset / Refresh View");
        JButton clearDbBtn = createStyledButton("Clear Database");

        buttonPanel.add(uploadStudentBtn);
        buttonPanel.add(uploadRoomBtn);
        buttonPanel.add(allocateBtn);
        buttonPanel.add(pdfBtn);
        buttonPanel.add(viewBtn);
        buttonPanel.add(clearDbBtn);

        add(buttonPanel, BorderLayout.WEST);

        // Center Table
        String[] columnNames = {"USN", "Name", "Branch", "Semester", "Allocated Room"};
        tableModel = new DefaultTableModel(columnNames, 0);
        table = new JTable(tableModel);
        table.setFillsViewportHeight(true);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(25);
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Seating Arrangement Status"));
        add(scrollPane, BorderLayout.CENTER);

        // Actions
        uploadStudentBtn.addActionListener(e -> uploadStudents());
        uploadRoomBtn.addActionListener(e -> uploadRooms());
        allocateBtn.addActionListener(e -> allocate());
        pdfBtn.addActionListener(e -> generatePDF());
        viewBtn.addActionListener(e -> refreshTable());
        clearDbBtn.addActionListener(e -> clearDatabase());
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setFocusPainted(false);
        return btn;
    }

    private void uploadStudents() {
        JFileChooser fileChooser = new JFileChooser();
        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                List<Student> students = excelService.readStudents(file);
                for (Student s : students) {
                    studentDAO.saveStudent(s);
                }
                JOptionPane.showMessageDialog(this, "Uploaded " + students.size() + " students successfully.");
                refreshTable();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error uploading file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void uploadRooms() {
        JFileChooser fileChooser = new JFileChooser();
        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                List<Room> rooms = excelService.readRooms(file);
                for (Room r : rooms) {
                    roomDAO.saveRoom(r);
                }
                JOptionPane.showMessageDialog(this, "Uploaded " + rooms.size() + " rooms successfully.");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error uploading file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void allocate() {
        try {
            seatingService.allocateSeats();
            JOptionPane.showMessageDialog(this, "Seating Allocated Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            refreshTable();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error allocating seats: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void generatePDF() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save PDF Report");
        fileChooser.setSelectedFile(new File("SeatingReport.pdf"));
        if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                pdfService.generateSeatingReport(fileChooser.getSelectedFile().getAbsolutePath());
                JOptionPane.showMessageDialog(this, "PDF Generated Successfully!");
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error generating PDF: " + e.getMessage());
            }
        }
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Student> students = studentDAO.getAllStudents();
        for (Student s : students) {
            tableModel.addRow(new Object[]{
                    s.getUsn(),
                    s.getName(),
                    s.getBranch(),
                    s.getSemester(),
                    s.getRoomNo() == null ? "Not Allocated" : s.getRoomNo()
            });
        }
    }

    private void clearDatabase() {
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to clear all data?", "Warning", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
             studentDAO.clearAll();
             roomDAO.clearAll();
             refreshTable();
             JOptionPane.showMessageDialog(this, "Database Cleared.");
        }
    }
}
