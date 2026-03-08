package hotel;

import hotel.domain.Hotel;
import hotel.io.DataManager;
import hotel.service.BookingService;
import hotel.ui.ConsoleMenu;

public class Main {
    public static void main(String[] args) {
        Hotel myHotel = new Hotel("Grand Java Hotel");

        BookingService bookingService = new BookingService(myHotel);

        // Формат: Номер кімнати, Місткість, Ціна за ніч
        bookingService.addRoomToHotel(101, 2, 1500.0);
        bookingService.addRoomToHotel(102, 1, 1000.0);
        bookingService.addRoomToHotel(201, 4, 2500.0);
        bookingService.addRoomToHotel(202, 2, 1800.0);

        // 4. Створюємо менеджер для роботи з файлами (імпорт/експорт)
        DataManager dataManager = new DataManager();

        // 5. Створюємо та запускаємо консольне меню
        ConsoleMenu menu = new ConsoleMenu(bookingService, dataManager);

        System.out.println("Вітаємо у системі управління готелем!");
        menu.start(); // Запускаємо безкінечний цикл меню
    }
}