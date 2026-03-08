package hotel.domain;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

public class Booking {
    private String bookingId;
    private Room room;
    private Visitor visitor;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private double totalPrice;

    public Booking(String bookingId, Room room, Visitor visitor, LocalDate checkInDate, LocalDate checkOutDate) {
        this.bookingId = bookingId;
        this.room = room;
        this.visitor = visitor;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalPrice = calculateTotalPrice(); // Одразу рахуємо ціну при створенні
    }

    // --- БІЗНЕС-ЛОГІКА ---
    // Метод обчислює загальну суму бронювання залежно від кількості днів
    public double calculateTotalPrice() {
        long days = ChronoUnit.DAYS.between(checkInDate, checkOutDate);
        if (days <= 0) {
            days = 1; // Рахуємо мінімум 1 добу, навіть якщо заїзд і виїзд в один день
        }
        return days * room.getPricePerNight();
    }

    // Геттери та Сеттери
    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
        this.totalPrice = calculateTotalPrice(); // Перераховуємо, якщо номер змінився
    }

    public Visitor getVisitor() {
        return visitor;
    }

    public void setVisitor(Visitor visitor) {
        this.visitor = visitor;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
        this.totalPrice = calculateTotalPrice(); // Перераховуємо ціну
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
        this.totalPrice = calculateTotalPrice(); // Перераховуємо ціну
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    // equals та hashCode для порівняння за унікальним ID бронювання
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Booking booking = (Booking) o;
        return Objects.equals(bookingId, booking.bookingId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookingId);
    }

    // Зручний вивід
    @Override
    public String toString() {
        return "Booking{" +
                "id='" + bookingId + '\'' +
                ", visitor=" + visitor.getFullName() +
                ", room=" + room.getRoomNumber() +
                ", in=" + checkInDate +
                ", out=" + checkOutDate +
                ", total=" + totalPrice +
                '}';
    }
}