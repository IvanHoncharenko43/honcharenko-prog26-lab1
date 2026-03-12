package org.example;

import org.example.DataStorage.DataStorage;
import org.example.DataStorage.FileDataStorage;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    private static final Hotel hotel = new Hotel("Grand Hotel");
    private static final DataStorage storage = new FileDataStorage();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Hotel hotel1 = new Hotel("Hotel 1");
        hotel1.addRoom(new Room(1, Room.RoomCapacity.DOUBLE_ROOM, Room.RoomDesign.DELUXE, true));
        hotel1.addRoom(new Room(2, Room.RoomCapacity.SINGLE_ROOM, Room.RoomDesign.PRESIDENTIAL, true));

        hotel.addRoom(new Room(101, Room.RoomCapacity.SINGLE_ROOM, Room.RoomDesign.STANDARD, true));
        hotel.addRoom(new Room(102, Room.RoomCapacity.DOUBLE_ROOM, Room.RoomDesign.DELUXE, true));
        hotel.addRoom(new Room(201, Room.RoomCapacity.TRIPLE_ROOM, Room.RoomDesign.PRESIDENTIAL, true));

        boolean running = true;
        while (running) {
            printMenu();
            String input = scanner.nextLine();
            try {
                int choice = Integer.parseInt(input);
                switch (choice) {
                    case 1:
                        showAllRooms(); break;
                    case 2:
                        showReservations(); break;
                    case 3:
                        addNewRoom(); break;
                    case 4:
                        removeRoom(); break;
                    case 5:
                        handleBooking(); break;
                    case 6:
                        handleExport(); break;
                    case 7:
                        handleImport(); break;
                    case 0:
                        running = false;
                        System.out.println("Гарного дня");
                        break;
                    default:
                        System.out.println("Невірний вибір. Спробуйте ще раз.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Введіть число");
            } catch (Exception e) {
                System.out.println("Помилка: " + e.getMessage());
            }
            System.out.println("------------------------------------------------");
        }
    }
    private static void printMenu() {
        System.out.println("\n--- МЕНЮ ГОТЕЛЮ '" + hotel.getName() + "' ---");
        System.out.println("1. Показати всі кімнати");
        System.out.println("2. Показати активні бронювання");
        System.out.println("3. Додати нову кімнату");
        System.out.println("4. Видалити кімнату");
        System.out.println("5. Забронювати кімнату");
        System.out.println("6. Експорт даних у файл");
        System.out.println("7. Імпорт даних з файлу");
        System.out.println("0. Вихід");
        System.out.print("Ваш вибір: ");
    }
    private static void showAllRooms() {
        System.out.println("\n--- СПИСОК КІМНАТ ---");
        if (hotel.getRooms().isEmpty()) {
            System.out.println("Кімнат немає");
        } else {
            for(Room room : hotel.getRooms()) {
                System.out.println(room);
            }
        }
    }
    private static void showReservations() {
        System.out.println("\n--- БРОНЮВАННЯ ---");
        if (hotel.getReservations().isEmpty()) {
            System.out.println("Бронювань немає");
        } else {
            for(Reservation reservation : hotel.getReservations()) {
                System.out.println(reservation);
            }
        }
    }
    private static void addNewRoom() {
        System.out.println("\n--- ДОДАВАННЯ КІМНАТИ ---");
        try {
            System.out.print("Введіть ID кімнати: ");
            int id = Integer.parseInt(scanner.nextLine());
            Room.RoomCapacity capacity = selectEnum(Room.RoomCapacity.values(), "Оберіть місткість:");
            Room.RoomDesign design = selectEnum(Room.RoomDesign.values(), "Оберіть дизайн:");
            Room newRoom = new Room(id, capacity, design, true);
            hotel.addRoom(newRoom);
            System.out.println("Кімнату додано");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }
    private static void removeRoom() {
        System.out.print("Введіть ID кімнати для видалення: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            hotel.removeRoomById(id);
            System.out.println("Кімнату видалено");
        } catch (NumberFormatException e) {
            System.out.println("ID має бути числом");
        }
        catch (IllegalArgumentException e) {
            System.out.println("Помилка створення: " + e.getMessage());
        }
    }

    private static void handleBooking() {
        System.out.println("\n--- РЕЄСТРАЦІЯ ГОСТЯ ---");
        try {
            System.out.print("Ім'я гостя: ");
            String name = scanner.nextLine();
            Room.RoomCapacity capacity = selectEnum(Room.RoomCapacity.values(), "Бажана місткість:");
            Room.RoomDesign design = selectEnum(Room.RoomDesign.values(), "Бажаний дизайн:");
            System.out.print("Кількість ночей: ");
            int nights = Integer.parseInt(scanner.nextLine());
            System.out.print("Бюджет клієнта: ");
            double money = Double.parseDouble(scanner.nextLine());
            LocalDate checkIn = LocalDate.now();
            LocalDate checkOut = checkIn.plusDays(nights);

            NewVisitorModel model = new NewVisitorModel(
                    name, capacity, design, checkIn, checkOut, money
            );
            Reservation result = hotel.registerVisitor(model, nights);
            System.out.println("Бронювання створено:");
            System.out.println(result);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Помилка бронювання: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Некоректні дані.");
        }
    }
    private static void handleExport() {
        System.out.print("Введіть назву файлу (.csv): ");
        String path = scanner.nextLine();
        hotel.exportRoomsToFile(storage, path);
        System.out.println("Дані експортовано");
    }
    private static void handleImport() {
        System.out.print("Введіть назву файлу для імпорту: ");
        String path = scanner.nextLine();
        hotel.importRoomsFromFile(storage, path);
        System.out.println("Завантажено " + hotel.getRooms().size() + " кімнат");
    }
    private static <T extends Enum<T>> T selectEnum(T[] values, String prompt) {
        System.out.println(prompt);
        for (int i = 0; i < values.length; i++) {
            System.out.println((i + 1) + ". " + values[i]);
        }
        while (true) {
            System.out.print("Ваш вибір (номер): ");
            try {
                int index = Integer.parseInt(scanner.nextLine()) - 1;
                if (index >= 0 && index < values.length) {
                    return values[index];
                }
            } catch (NumberFormatException ignored) {}
            System.out.println("Невірний номер, спробуйте ще раз");
        }
    }
}