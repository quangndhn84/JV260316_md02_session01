package output;

public class Demo {
    public static void main(String[] args) {
        //1. In ra câu Rikkei Education, in xong con trỏ ở cuối dòng
        System.out.print("Rikkei Education");
        //2. In ra câu Xin chào các bạn, in xong xuống dòng
        System.out.println(" - Xin chào các bạn");
        /*
         * 3. In chuỗi có định dạng
         *   - Các định dạng:
         *       int : %d
         *       float,double : %f
         *       String : %s
         *       boolean : %b
         *       char : %c
         *   - Cú pháp
         *       System.out.printf("Control String",value1,value2,value3....)
         * */
        //In ra thông tin sinh viên
        //Căn chỉnh code (format code: Alt + Ctrl + F)
        System.out.printf("\tMã SV: %s - Tên SV: %s - Tuổi: %d - Giới tính: %b\n",
                "SV001", "Nguyễn Văn A", 22, true);
        //4. System.err.println("Content"): In các lỗi
        System.err.println("Hệ thống đang gặp lỗi");
    }
}
