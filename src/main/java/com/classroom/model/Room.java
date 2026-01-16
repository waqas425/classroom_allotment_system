package com.classroom.model;

public class Room {
    private String roomNo;
    private int capacity;

    public Room(String roomNo, int capacity) {
        this.roomNo = roomNo;
        this.capacity = capacity;
    }

    public String getRoomNo() { return roomNo; }
    public void setRoomNo(String roomNo) { this.roomNo = roomNo; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    @Override
    public String toString() {
        return "Room{" + "roomNo='" + roomNo + '\'' + ", capacity=" + capacity + '}';
    }
}
