package hotel.service;

import hotel.domain.Booking;
import hotel.domain.Hotel;
import hotel.domain.Room;
import hotel.domain.Visitor;

import java.time.LocalDate;
import java.util.List;

public class BookingService {
    private Hotel hotel;

    // Конструктор приймає готель, яким ми будемо керувати
    public BookingService(Hotel hotel) {
        this.hotel = hotel;
    }

    // Реєстрація нового відвідувача
    public Visitor registerVisitor(int id, String name, String phone) {
        Visitor visitor = new Visitor(id, name, phone);
        hotel.addVisitor(visitor);
        return visitor;
    }

    // Додавання нового номера в готель
    public Room addRoomToHotel(int roomNumber, int capacity, double price) {
        Room room = new Room(roomNumber, capacity, price);
        hotel.addRoom(room);
        return room;
    }

    // Отримання списку вільних номерів
    public List<Room> getAvailableRooms() {
        return hotel.getAvailableRooms();
    }

    // Створення бронювання
    public Booking createBooking(Visitor visitor, Room room, LocalDate checkIn, LocalDate checkOut) {
        // Делегуємо логіку створення бронювання класу Hotel
        return hotel.bookRoom(visitor, room, checkIn, checkOut);
    }

    // Отримання списку всіх бронювань
    public List<Booking> getAllBookings() {
        return hotel.getBookings();
    }

    // Отримання списку всіх відвідувачів
    public List<Visitor> getAllVisitors() {
        return hotel.getVisitors();
    }

    // Отримання списку всіх номерів
    public List<Room> getAllRooms() {
        return hotel.getRooms();
    }

    // Повертає сам готель
    public Hotel getHotel() {
        return hotel;
    }
}