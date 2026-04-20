package example;

import java.util.Scanner;

public class InputOutputDemo {
    /*
     * 1. Xây dựng lớp InputOutputDemo trong package re
     * 2. Tạo 1 phương thức main trong lớp
     * 3. Nhập thông tin sách gồm:
     *   - Mã sách
     *   - Tên sách
     *   - Giá
     *   - Năm xuất bản
     *   - Tác giả
     *   - Trạng thái sách (true - hoạt động | false - Không hoạt động)
     * 4. In ra thông tin sách (trạng thái in ra là hoạt động hoặc không hoạt động)
     * */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập vào mã sách:");
        String bookId = scanner.nextLine();
        System.out.println("Nhập vào tên sách:");
        String bookName = scanner.nextLine();
        System.out.println("Nhập vào giá sách:");
        float price = Float.parseFloat(scanner.nextLine());
        System.out.println("Nhập vào năm xuất bản:");
        int year = Integer.parseInt(scanner.nextLine());
        System.out.println("Nhập vào tác giả:");
        String author = scanner.nextLine();
        System.out.println("Nhập vào trạng thái sách:");
        boolean status = Boolean.parseBoolean(scanner.nextLine());
        System.out.printf("Mã sách: %s - Tên sách: %s - Giá: %.1f\n",
                bookId, bookName, price);
        System.out.printf("NXB: %d - Tác giả: %s - Trạng thái: %s\n",
                year, author, status ? "Hoạt động" : "Không hoạt động");
    }
}
