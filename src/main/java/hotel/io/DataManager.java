package hotel.io;

import hotel.domain.Room;

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class DataManager {

    // Експорт номерів у CSV файл із сортуванням
    public void exportRoomsToCSV(List<Room> rooms, String filePath, boolean sortByPrice) {
        // Сортування (вимога лабораторної роботи)
        List<Room> sortedRooms = new ArrayList<>(rooms);
        if (sortByPrice) {
            // Сортуємо за ціною (від найдешевшого до найдорожчого)
            sortedRooms.sort(Comparator.comparingDouble(Room::getPricePerNight));
        } else {
            sortedRooms.sort(Comparator.comparingInt(Room::getRoomNumber));
        }

        // Використовуємо try-with-resources для автоматичного закриття файлу
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            // Записуємо заголовок CSV
            writer.write("RoomNumber,Capacity,PricePerNight,IsAvailable");
            writer.newLine();

            // Записуємо дані кожного номера
            for (Room room : sortedRooms) {
                writer.write(room.getRoomNumber() + "," +
                        room.getCapacity() + "," +
                        room.getPricePerNight() + "," +
                        room.isAvailable());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Помилка при експорті даних: " + e.getMessage());
        }
    }

    // Імпорт номерів з CSV файлу
    public List<Room> importRoomsFromCSV(String filePath) {
        List<Room> importedRooms = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isFirstLine = true;

            while ((line = reader.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false; // Пропускаємо рядок із заголовком
                    continue;
                }

                // Розбиваємо рядок по комі
                String[] data = line.split(",");
                if (data.length == 4) {
                    int roomNumber = Integer.parseInt(data[0]);
                    int capacity = Integer.parseInt(data[1]);
                    double price = Double.parseDouble(data[2]);
                    boolean isAvailable = Boolean.parseBoolean(data[3]);

                    // Відновлюємо об'єкт Room
                    Room room = new Room(roomNumber, capacity, price);
                    room.setAvailable(isAvailable);
                    importedRooms.add(room);
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Помилка при імпорті даних: " + e.getMessage());
        }

        return importedRooms;
    }
}