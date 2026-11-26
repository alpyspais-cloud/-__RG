
import java.util.Scanner;

public class HotelManagementSystem {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

     

        System.out.println("===== ИНФОРМАЦИЯ О ГОСТИНИЦЕ =====");

        System.out.print("Название гостиницы: ");
        String hotelName = scanner.nextLine();

        System.out.print("Адрес гостиницы: ");
        String hotelAddress = scanner.nextLine();

        System.out.print("Телефон гостиницы: ");
        String hotelPhone = scanner.nextLine();

        System.out.print("Общее количество номеров: ");
        int totalRooms = scanner.nextInt();

        System.out.print("Количество свободных номеров: ");
        int availableRooms = scanner.nextInt();

        System.out.print("Рейтинг гостиницы (double): ");
        double hotelRating = scanner.nextDouble();

        System.out.print("Категория гостиницы (A, B, C): ");
        char hotelCategory = scanner.next().charAt(0);

        System.out.print("Гостиница открыта? (true/false): ");
        boolean isOpen = scanner.nextBoolean();

        
        float hotelRatingFloat = (float) hotelRating;

        long bookingId = 100001L;

        System.out.println("\n--- Данные гостиницы ---");
        System.out.println("Название: " + hotelName);
        System.out.println("Адрес: " + hotelAddress);
        System.out.println("Телефон: " + hotelPhone);
        System.out.println("Всего номеров: " + totalRooms);
        System.out.println("Свободных номеров: " + availableRooms);
        System.out.println("Рейтинг: " + hotelRating);
        System.out.println("Рейтинг (float): " + hotelRatingFloat);
        System.out.println("Категория: " + hotelCategory);
        System.out.println("Работает: " + isOpen);
        System.out.println("ID бронирования: " + bookingId);



        System.out.println("\n===== ИНФОРМАЦИЯ О КЛИЕНТЕ =====");

        scanner.nextLine(); // Очистка буфера

        System.out.print("ФИО клиента: ");
        String clientName = scanner.nextLine();

        System.out.print("Возраст клиента: ");
        int clientAge = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Номер документа (тестовые данные): ");
        String clientPassport = scanner.nextLine();

        System.out.print("Телефон клиента: ");
        String clientPhone = scanner.nextLine();

        System.out.print("Баланс клиента: ");
        double clientBalance = scanner.nextDouble();

        System.out.print("Клиент зарегистрирован? (true/false): ");
        boolean isRegistered = scanner.nextBoolean();

        System.out.println("\n--- АНКЕТА КЛИЕНТА ---");
        System.out.println("ФИО: " + clientName);
        System.out.println("Возраст: " + clientAge);
        System.out.println("Документ: " + clientPassport);
        System.out.println("Телефон: " + clientPhone);
        System.out.println("Баланс: " + clientBalance + " тенге");
        System.out.println("Регистрация: " + isRegistered);



        System.out.println("\n===== ИНФОРМАЦИЯ О НОМЕРЕ =====");

        System.out.print("Номер комнаты: ");
        int roomNumber = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Тип номера (Standard, Deluxe, Lux): ");
        String roomType = scanner.nextLine();

        System.out.print("Стоимость проживания за сутки: ");
        double roomPrice = scanner.nextDouble();

        System.out.print("Этаж: ");
        int roomFloor = scanner.nextInt();

        System.out.print("Есть Wi-Fi? (true/false): ");
        boolean hasWiFi = scanner.nextBoolean();

        System.out.print("Количество кроватей: ");
        int bedCount = scanner.nextInt();

        System.out.print("Статус номера (F - свободен, B - занят): ");
        char roomStatus = scanner.next().charAt(0);

        System.out.println("\n--- ДАННЫЕ НОМЕРА ---");
        System.out.println("Номер комнаты: " + roomNumber);
        System.out.println("Тип: " + roomType);
        System.out.println("Цена за сутки: " + roomPrice + " тенге");
        System.out.println("Этаж: " + roomFloor);
        System.out.println("Wi-Fi: " + hasWiFi);
        System.out.println("Кроватей: " + bedCount);
        System.out.println("Статус: " + roomStatus);



        System.out.println("\n===== БРОНИРОВАНИЕ =====");

        System.out.print("Количество дней проживания: ");
        int daysOfStay = scanner.nextInt();

        // Полная стоимость без скидки
        double totalCost = roomPrice * daysOfStay;

        System.out.println("Полная стоимость: " + totalCost + " тенге");

        System.out.print("Размер скидки (%): ");
        double discount = scanner.nextDouble();

        // Расчёт скидки
        double discountAmount = totalCost * discount / 100;

        // Итоговая стоимость
        double finalCost = totalCost - discountAmount;

        System.out.println("Сумма скидки: " + discountAmount + " тенге");
        System.out.println("Итоговая стоимость: " + finalCost + " тенге");

        System.out.print("Внесённая оплата: ");
        double paymentAmount = scanner.nextDouble();

        // Остаток задолженности
        double debt = finalCost - paymentAmount;

        // Статус бронирования
        String bookingStatus;

        if (paymentAmount >= finalCost) {
            bookingStatus = "Оплачено полностью";
        } else if (paymentAmount > 0) {
            bookingStatus = "Частично оплачено";
        } else {
            bookingStatus = "Ожидает оплаты";
        }


       
        System.out.println("\n");
        System.out.println("==========================================");
        System.out.println("       ОТЧЁТ О БРОНИРОВАНИИ");
        System.out.println("==========================================");

        System.out.println("ID бронирования: " + bookingId);
        System.out.println("Гостиница: " + hotelName);
        System.out.println("Клиент: " + clientName);
        System.out.println("Номер комнаты: " + roomNumber);
        System.out.println("Тип номера: " + roomType);
        System.out.println("Количество дней: " + daysOfStay);

        System.out.println("------------------------------------------");

        System.out.println("Цена за сутки: " + roomPrice + " тенге");
        System.out.println("Полная стоимость: " + totalCost + " тенге");
        System.out.println("Скидка: " + discount + "%");
        System.out.println("Сумма скидки: " + discountAmount + " тенге");
        System.out.println("Итоговая сумма: " + finalCost + " тенге");

        System.out.println("------------------------------------------");

        System.out.println("Внесённая оплата: " + paymentAmount + " тенге");

        if (debt > 0) {
            System.out.println("Остаток задолженности: " + debt + " тенге");
        } else {
            System.out.println("Остаток задолженности: 0 тенге");
        }

        System.out.println("Статус бронирования: " + bookingStatus);

        System.out.println("==========================================");

        scanner.close();
    }
}
