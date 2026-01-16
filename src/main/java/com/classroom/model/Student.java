package com.classroom.model;

public class Student {
    private String usn;
    private String name;
    private String branch;
    private int semester;
    private String roomNo; // Assigned room

    public Student(String usn, String name, String branch, int semester) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.semester = semester;
    }

    public Student(String usn, String name, String branch, int semester, String roomNo) {
        this(usn, name, branch, semester);
        this.roomNo = roomNo;
    }

    public String getUsn() { return usn; }
    public void setUsn(String usn) { this.usn = usn; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }

    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }

    public String getRoomNo() { return roomNo; }
    public void setRoomNo(String roomNo) { this.roomNo = roomNo; }

    @Override
    public String toString() {
        return "Student{" + "usn='" + usn + '\'' + ", name='" + name + '\'' + ", roomNo='" + roomNo + '\'' + '}';
    }
}
