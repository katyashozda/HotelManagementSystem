package hotel.ui;

import hotel.domain.Booking;
import hotel.domain.Room;
import hotel.domain.Visitor;
import hotel.io.DataManager;
import hotel.service.BookingService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {
    private final BookingService bookingService;
    private final DataManager dataManager;
    private final Scanner scanner;

    // Конструктор приймає сервіс та менеджер даних
    public ConsoleMenu(BookingService bookingService, DataManager dataManager) {
        this.bookingService = bookingService;
        this.dataManager = dataManager;
        this.scanner = new Scanner(System.in);
    }

    // Головний метод запуску меню
    public void start() {
        boolean running = true;
        while (running) {
            System.out.println("\n--- Система Управління Готелем ---");
            System.out.println("1. Переглянути всі номери");
            System.out.println("2. Переглянути вільні номери");
            System.out.println("3. Зареєструвати відвідувача");
            System.out.println("4. Забронювати номер");
            System.out.println("5. Переглянути всі бронювання");
            System.out.println("6. Експортувати номери у файл (CSV)");
            System.out.println("7. Імпортувати номери з файлу (CSV)");
            System.out.println("0. Вийти");
            System.out.print("Оберіть опцію: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1": showAllRooms(); break;
                case "2": showAvailableRooms(); break;
                case "3": registerVisitor(); break;
                case "4": bookRoom(); break;
                case "5": showAllBookings(); break;
                case "6": exportData(); break;
                case "7": importData(); break;
                case "0":
                    running = false;
                    System.out.println("Вихід з програми...");
                    break;
                default:
                    System.out.println("Невірний вибір. Спробуйте ще раз.");
            }
        }
    }

    private void showAllRooms() {
        System.out.println("\n--- Всі номери ---");
        for (Room room : bookingService.getAllRooms()) {
            System.out.println(room);
        }
    }

    private void showAvailableRooms() {
        System.out.println("\n--- Вільні номери ---");
        for (Room room : bookingService.getAvailableRooms()) {
            System.out.println(room);
        }
    }

    private void registerVisitor() {
        System.out.println("\n--- Реєстрація відвідувача ---");
        try {
            System.out.print("Введіть ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            System.out.print("Введіть ПІБ: ");
            String name = scanner.nextLine();
            System.out.print("Введіть номер телефону: ");
            String phone = scanner.nextLine();

            Visitor visitor = bookingService.registerVisitor(id, name, phone);
            System.out.println("Відвідувача успішно зареєстровано: " + visitor);
        } catch (NumberFormatException e) {
            System.out.println("Помилка: ID має бути числом.");
        }
    }

    private void bookRoom() {
        System.out.println("\n--- Бронювання номера ---");
        try {
            System.out.print("Введіть ID відвідувача: ");
            int visitorId = Integer.parseInt(scanner.nextLine());
            Visitor visitor = bookingService.getAllVisitors().stream()
                    .filter(v -> v.getId() == visitorId)
                    .findFirst()
                    .orElse(null);

            if (visitor == null) {
                System.out.println("Відвідувача з таким ID не знайдено.");
                return;
            }

            System.out.print("Введіть номер кімнати: ");
            int roomNumber = Integer.parseInt(scanner.nextLine());
            Room room = bookingService.getAllRooms().stream()
                    .filter(r -> r.getRoomNumber() == roomNumber)
                    .findFirst()
                    .orElse(null);

            if (room == null || !room.isAvailable()) {
                System.out.println("Кімнату не знайдено або вона вже зайнята.");
                return;
            }

            System.out.print("Введіть дату заїзду (YYYY-MM-DD): ");
            LocalDate checkIn = LocalDate.parse(scanner.nextLine());
            System.out.print("Введіть дату виїзду (YYYY-MM-DD): ");
            LocalDate checkOut = LocalDate.parse(scanner.nextLine());

            Booking booking = bookingService.createBooking(visitor, room, checkIn, checkOut);
            System.out.println("Успішне бронювання! Деталі: " + booking);

        } catch (NumberFormatException e) {
            System.out.println("Помилка: Невірний формат числа.");
        } catch (DateTimeParseException e) {
            System.out.println("Помилка: Невірний формат дати. Використовуйте YYYY-MM-DD.");
        } catch (Exception e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    private void showAllBookings() {
        System.out.println("\n--- Всі бронювання ---");
        for (Booking booking : bookingService.getAllBookings()) {
            System.out.println(booking);
        }
    }

    private void exportData() {
        System.out.print("Введіть назву файлу для експорту (наприклад, rooms.csv): ");
        String filename = scanner.nextLine();
        System.out.print("Сортувати за ціною? (так/ні): ");
        boolean sort = scanner.nextLine().equalsIgnoreCase("так");

        dataManager.exportRoomsToCSV(bookingService.getAllRooms(), filename, sort);
        System.out.println("Дані експортовано.");
    }

    private void importData() {
        System.out.print("Введіть назву файлу для імпорту (наприклад, rooms.csv): ");
        String filename = scanner.nextLine();
        List<Room> importedRooms = dataManager.importRoomsFromCSV(filename);

        System.out.println("Імпортовано " + importedRooms.size() + " номерів.");
        for (Room room : importedRooms) {
            System.out.println(room);
        }
    }
}