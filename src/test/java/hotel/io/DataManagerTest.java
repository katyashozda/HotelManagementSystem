package hotel.io;

import hotel.domain.Room;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DataManagerTest {
    private DataManager dataManager;
    private final String testFilePath = "test_rooms.csv";

    @BeforeEach
    void setUp() {
        dataManager = new DataManager();
    }

    @AfterEach
    void tearDown() throws IOException {
        Files.deleteIfExists(Path.of(testFilePath));
    }

    // 7. Тест: Експорт даних з використанням МОК-об'єктів (вимога лабораторної)
    @Test
    void testExportData_WithMockObjects() {
        // Створюємо "фейкові" (мок) об'єкти кімнат замість справжніх
        Room mockRoom1 = Mockito.mock(Room.class);
        when(mockRoom1.getRoomNumber()).thenReturn(101);
        when(mockRoom1.getCapacity()).thenReturn(2);
        when(mockRoom1.getPricePerNight()).thenReturn(2000.0);
        when(mockRoom1.isAvailable()).thenReturn(true);

        Room mockRoom2 = Mockito.mock(Room.class);
        when(mockRoom2.getRoomNumber()).thenReturn(102);
        when(mockRoom2.getCapacity()).thenReturn(1);
        when(mockRoom2.getPricePerNight()).thenReturn(1000.0);
        when(mockRoom2.isAvailable()).thenReturn(false);

        List<Room> mockRooms = Arrays.asList(mockRoom1, mockRoom2);

        // Викликаємо метод експорту з моками (сортування за ціною = true)
        dataManager.exportRoomsToCSV(mockRooms, testFilePath, true);

        File file = new File(testFilePath);
        assertTrue(file.exists(), "Файл має бути створений після експорту");

        // Перевіряємо, що наш DataManager дійсно "звертався" до мок-об'єктів за ціною для сортування
        verify(mockRoom1, atLeastOnce()).getPricePerNight();
        verify(mockRoom2, atLeastOnce()).getPricePerNight();
    }

    // 8. Тест: Успішний імпорт валідних даних
    @Test
    void testImportData_SuccessfulImport() throws IOException {
        // Штучно створюємо файл для імпорту
        String csvContent = "RoomNumber,Capacity,PricePerNight,IsAvailable\n" + "105,2,1500.0,true\n";
        Files.writeString(Path.of(testFilePath), csvContent);

        List<Room> importedRooms = dataManager.importRoomsFromCSV(testFilePath);

        assertEquals(1, importedRooms.size(), "Має бути імпортовано 1 номер");
        assertEquals(105, importedRooms.get(0).getRoomNumber());
        assertEquals(1500.0, importedRooms.get(0).getPricePerNight());
    }

    // 9. Тест: Обробка невалідних даних (неіснуючий файл)
    @Test
    void testImportData_InvalidFile_ReturnsEmptyList() {
        List<Room> importedRooms = dataManager.importRoomsFromCSV("non_existent_file.csv");

        assertTrue(importedRooms.isEmpty(), "Список має бути порожнім, якщо файл не знайдено");
    }
}