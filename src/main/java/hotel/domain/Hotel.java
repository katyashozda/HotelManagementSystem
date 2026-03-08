package hotel.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Hotel {
    private String name;
    private List<Room> rooms;
    private List<Visitor> visitors;
    private List<Booking> bookings;

    public Hotel(String name) {
        this.name = name;
        this.rooms = new ArrayList<>();
        this.visitors = new ArrayList<>();
        this.bookings = new ArrayList<>();
    }

    // --- БІЗНЕС-ЛОГІКА ---
    // Додавання нового номера в готель
    public void addRoom(Room room) {
        if (!rooms.contains(room)) {
            rooms.add(room);
        }
    }

    // Додавання нового відвідувача
    public void addVisitor(Visitor visitor) {
        if (!visitors.contains(visitor)) {
            visitors.add(visitor);
        }
    }

    // Отримання списку лише вільних номерів
    public List<Room> getAvailableRooms() {
        List<Room> availableRooms = new ArrayList<>();
        for (Room room : rooms) {
            if (room.isAvailable()) {
                availableRooms.add(room);
            }
        }
        return availableRooms;
    }

    // Бронювання номера
    public Booking bookRoom(Visitor visitor, Room room, LocalDate checkIn, LocalDate checkOut) {
        if (!room.isAvailable()) {
            throw new IllegalStateException("Цей номер вже зайнятий!");
        }

        // Генеруємо простий ID для бронювання
        String bookingId = "BOOK-" + (bookings.size() + 1);
        Booking booking = new Booking(bookingId, room, visitor, checkIn, checkOut);

        // Оновлюємо статус номера на "зайнятий"
        room.setAvailable(false);
        bookings.add(booking);

        return booking;
    }

    // Геттери та Сеттери
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public void setRooms(List<Room> rooms) {
        this.rooms = rooms;
    }

    public List<Visitor> getVisitors() {
        return visitors;
    }

    public void setVisitors(List<Visitor> visitors) {
        this.visitors = visitors;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    // equals та hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Hotel hotel = (Hotel) o;
        return Objects.equals(name, hotel.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public String toString() {
        return "Hotel{" +
                "name='" + name + '\'' +
                ", totalRooms=" + rooms.size() +
                ", totalVisitors=" + visitors.size() +
                ", totalBookings=" + bookings.size() +
                '}';
    }
}