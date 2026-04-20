package input;


import java.sql.SQLOutput;
import java.util.Scanner;

public class Demo {
    /*
     * NHẬP DỮ LIỆU:
     *   - B1: Khởi tạo đối tượng scanner từ lớp java.util.Scanner
     *   - B2: Thông báo nhập (output)
     *   - B3: Sử dụng các phương thức của scanner để lấy dữ liệu nhập và lưu vào biến
     *       + nextLine(): lấy giá trị 1 chuỗi
     *       + nextInt(): lấy giá trị 1 số nguyên
     *       + nextFloat(), nextDouble(): Lấy giá trị số thực
     *       + nextBoolean(): lấy giá trị boolean
     *       + nextLine().chartAt(0): lấy 1 ký tự
     * */
    public static void main(String[] args) {
        //1. Nhập thông tin sinh viên và in thông tin sinh viên
        //Mã sinh viên
        //B1: Khai báo đối tượng scanner
        Scanner scanner = new Scanner(System.in);
        //B2: Thông báo nhập
        System.out.println("Nhập vào mã sinh viên:");
        //B3: Sử dụng các phương thức của Scanner lấy giá trị nhập lưu vào biến
        String studentId = scanner.nextLine();
        //Tên sinh viên
        System.out.println("Nhập vào tên sinh viên:");
        String studentName = scanner.nextLine();
        //Tuổi
        System.out.println("Nhập vào tuổi sinh viên:");
//        int age = scanner.nextInt();
        int age = Integer.parseInt(scanner.nextLine());
        //Giới tính
        System.out.println("Nhập vào giới tính sinh viên:");
//        boolean sex = scanner.nextBoolean();
//        scanner.nextLine();
        boolean sex = Boolean.parseBoolean(scanner.nextLine());
        //Địa chỉ
        System.out.println("Nhập vào địa chỉ của sinh viên:");
        String address = scanner.nextLine();
        /*
         * Xóa enter trong bộ nhớ đệm
         * C1: sau khi nhập sử dụng scanner.nextLine()
         * C2: Lấy dữ liệu vào là String --> convert sang kiểu dữ liệu mong muốn
         *   Convert String sang các kiểu dữ liệu khác:
         *   - String --> int: Integer.parseInt("String")
         *   - String --> float: Float.parseFloat("String")
         *   - String --> double: Double.parseDouble("String")
         *   - String --> boolean: Boolean.parseBoolean("String")
         * */
        //IN THÔNG TIN SINH VIÊN
        System.out.printf("Mã SV: %s - Tên SV: %s - Tuổi: %d\n", studentId, studentName, age);
        System.out.printf("Giới tính: %b - Địa chỉ: %s\n", sex, address);
    }
}
