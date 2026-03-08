package hotel.domain;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class HotelTest {

    // 1. Тест: Додавання лише унікальних номерів
    @Test
    void testAddRoom_AddsOnlyUniqueRooms() {
        Hotel hotel = new Hotel("Test Hotel");
        Room room = new Room(101, 2, 1000.0);

        hotel.addRoom(room);
        hotel.addRoom(room); // Спроба додати той самий номер ще раз

        assertEquals(1, hotel.getRooms().size(), "В готелі має бути лише 1 номер");
    }

    // 2. Тест: Отримання лише вільних номерів
    @Test
    void testGetAvailableRooms_ReturnsOnlyFreeRooms() {
        Hotel hotel = new Hotel("Test");
        Room room1 = new Room(101, 2, 1000);
        Room room2 = new Room(102, 2, 1000);
        room2.setAvailable(false); // Робимо другий номер зайнятим

        hotel.addRoom(room1);
        hotel.addRoom(room2);

        List<Room> freeRooms = hotel.getAvailableRooms();

        assertEquals(1, freeRooms.size(), "Має повернутися лише 1 вільний номер");
        assertEquals(101, freeRooms.get(0).getRoomNumber());
    }

    // 3. Тест: Успішне бронювання
    @Test
    void testBookRoom_Success() {
        Hotel hotel = new Hotel("Test");
        Room room = new Room(101, 2, 1000);
        hotel.addRoom(room);
        Visitor visitor = new Visitor(1, "Іван", "12345");

        Booking booking = hotel.bookRoom(visitor, room, LocalDate.now(), LocalDate.now().plusDays(2));

        assertNotNull(booking, "Бронювання має бути створене");
        assertFalse(room.isAvailable(), "Після бронювання номер має стати зайнятим");
        assertEquals(1, hotel.getBookings().size());
    }

    // 4. Тест: Обробка виняткових ситуацій (спроба забронювати зайнятий номер)
    @Test
    void testBookRoom_ThrowsExceptionWhenRoomIsOccupied() {
        Hotel hotel = new Hotel("Test");
        Room room = new Room(101, 2, 1000);
        room.setAvailable(false); // Номер вже зайнятий
        hotel.addRoom(room);
        Visitor visitor = new Visitor(1, "Іван", "12345");

        // Перевіряємо, чи викидається помилка IllegalStateException
        assertThrows(IllegalStateException.class, () -> {
            hotel.bookRoom(visitor, room, LocalDate.now(), LocalDate.now().plusDays(1));
        });
    }

    // 5. Тест: Розрахунок ціни для звичайного бронювання (кілька днів)
    @Test
    void testCalculateTotalPrice_NormalBooking() {
        Room room = new Room(101, 2, 1500.0);
        Visitor visitor = new Visitor(1, "Іван", "123");
        LocalDate checkIn = LocalDate.of(2026, 3, 10);
        LocalDate checkOut = LocalDate.of(2026, 3, 12); // 2 дні

        Booking booking = new Booking("BOOK-1", room, visitor, checkIn, checkOut);

        assertEquals(3000.0, booking.getTotalPrice(), "Ціна має бути 1500 * 2 = 3000");
    }

    // 6. Тест: Розрахунок ціни (граничний випадок - заїзд і виїзд в один день)
    @Test
    void testCalculateTotalPrice_SameDayBooking() {
        Room room = new Room(101, 2, 1500.0);
        Visitor visitor = new Visitor(1, "Іван", "123");
        LocalDate checkIn = LocalDate.of(2026, 3, 10);
        LocalDate checkOut = LocalDate.of(2026, 3, 10); // Той самий день

        Booking booking = new Booking("B-1", room, visitor, checkIn, checkOut);

        assertEquals(1500.0, booking.getTotalPrice(), "Мінімальна ціна має бути за 1 добу (1500)");
    }
}