package hotel.domain;

import java.util.Objects;

public class Room {
    private int roomNumber;
    private int capacity;
    private double pricePerNight;
    private boolean isAvailable;

    public Room(int roomNumber, int capacity, double pricePerNight) {
        this.roomNumber = roomNumber;
        this.capacity = capacity;
        this.pricePerNight = pricePerNight;
        this.isAvailable = true; // За замовчуванням номер вільний
    }

    // Геттери та Сеттери
    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    // Метод equals для порівняння об'єктів
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Room room = (Room) o;
        return roomNumber == room.roomNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hash(roomNumber);
    }

    // Зручний вивід інформації про номер
    @Override
    public String toString() {
        return "Room(" +
                "number=" + roomNumber +
                ", capacity=" + capacity +
                ", price=" + pricePerNight +
                ", available=" + isAvailable +
                ')';
    }
}