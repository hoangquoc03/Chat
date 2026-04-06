package org.example;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import model.Message;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static List<Message> messages = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== MENU CHAT =====");
            System.out.println("1. Gửi tin nhắn");
            System.out.println("2. Xem lịch sử chat");
            System.out.println("3. Lọc tin nhắn theo người gửi");
            System.out.println("4. Lọc tin nhắn theo ngày");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> sendMessage();
                case 2 -> showHistory();
                case 3 -> filterBySender();
                case 4 -> filterByDate();
                case 0 -> {
                    System.out.println("Thoát chương trình.");
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void sendMessage() {
        System.out.print("Nhập tên người gửi: ");
        String sender = scanner.nextLine();
        System.out.print("Nhập nội dung: ");
        String content = scanner.nextLine();

        LocalDateTime now = LocalDateTime.now();
        messages.add(new Message(sender, content, now));
        System.out.println("Tin nhắn đã được gửi!");
    }

    private static void showHistory() {
        if (messages.isEmpty()) {
            System.out.println("Chưa có tin nhắn nào.");
        } else {
            messages.forEach(System.out::println);
        }
    }

    private static void filterBySender() {
        System.out.print("Nhập tên người gửi cần lọc: ");
        String sender = scanner.nextLine();

        List<Message> filtered = messages.stream()
                .filter(m -> m.getSender().equalsIgnoreCase(sender))
                .collect(Collectors.toList());

        if (filtered.isEmpty()) {
            System.out.println("Không có tin nhắn nào từ người gửi này.");
        } else {
            filtered.forEach(System.out::println);
        }
    }

    private static void filterByDate() {
        System.out.print("Nhập ngày cần lọc (dd/MM/yyyy): ");
        String dateStr = scanner.nextLine();

        try {
            LocalDate date = LocalDate.parse(dateStr, dateFormatter);

            List<Message> filtered = messages.stream()
                    .filter(m -> m.getTimestamp().toLocalDate().equals(date))
                    .collect(Collectors.toList());

            if (filtered.isEmpty()) {
                System.out.println("Không có tin nhắn nào trong ngày này.");
            } else {
                filtered.forEach(System.out::println);
            }
        } catch (DateTimeParseException e) {
            System.out.println("Sai định dạng ngày! Vui lòng nhập lại theo dd/MM/yyyy.");
        }
    }
}