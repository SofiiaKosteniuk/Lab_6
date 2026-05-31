package com.example.realestate.model;

import java.io.Serializable;

public class RealEstate implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String address;
    private int rooms;
    private double livingArea;
    private double totalArea;
    private int floor;
    private double price;
    private String ownerPhone;

    // Порожній конструктор
    public RealEstate() {}

    // Конструктор для створення нових записів ріелтором (без ID, бо БД сама його згенерує)
    public RealEstate(String address, int rooms, double livingArea, double totalArea, int floor, double price, String ownerPhone) {
        this.address = address;
        this.rooms = rooms;
        this.livingArea = livingArea;
        this.totalArea = totalArea;
        this.floor = floor;
        this.price = price;
        this.ownerPhone = ownerPhone;
    }

    // Конструктор для зчитування з файлу БД (вже з ID)
    public RealEstate(int id, String address, int rooms, double livingArea, double totalArea, int floor, double price, String ownerPhone) {
        this.id = id;
        this.address = address;
        this.rooms = rooms;
        this.livingArea = livingArea;
        this.totalArea = totalArea;
        this.floor = floor;
        this.price = price;
        this.ownerPhone = ownerPhone;
    }

    // Геттери та сеттери, щоб JavaFX TableView бачив дані
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public int getRooms() { return rooms; }
    public void setRooms(int rooms) { this.rooms = rooms; }

    public double getLivingArea() { return livingArea; }
    public void setLivingArea(double livingArea) { this.livingArea = livingArea; }

    public double getTotalArea() { return totalArea; }
    public void setTotalArea(double totalArea) { this.totalArea = totalArea; }

    public int getFloor() { return floor; }
    public void setFloor(int floor) { this.floor = floor; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getOwnerPhone() { return ownerPhone; }
    public void setOwnerPhone(String ownerPhone) { this.ownerPhone = ownerPhone; }
}