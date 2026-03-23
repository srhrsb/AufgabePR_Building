package com.brh;

public class House extends Building {

    private int roomCount;


    public House(String id, String name, double area, int roomCount) {
        super(id, name, area);
        this.roomCount = roomCount;
    }

    public int getRoomCount() {
        return roomCount;
    }

    public void setRoomCount(int roomCount) {
        this.roomCount = roomCount;
    }
}
