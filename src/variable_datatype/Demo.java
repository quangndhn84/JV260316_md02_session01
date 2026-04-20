package variable_datatype;

public class Demo {
    /*
    * 1. Cú pháp khai báo biến:
    *   Datatype variableName;
    * 2. Cú pháp khai báo và khởi tạo biến
    *   Datatype variableName = value
    * 3. Khai báo và khởi tạo các biến cùng kiểu dữ liẹu
    *   Datatyoe variable1 = value1, variable2 = value2....
    * 4. Gán giá trị cho các biến bằng toán tử =
    * 5. Quy tắc đặt tên biến: 3 quy tắc + 2 khuyến cáo
    *   - Bắt đầu là ký tự anphabet viết thường + '_' + '$'
    *   - Không chứa các ký tự đặc biệt trừ '_' và '$'
    *   - Không được trùng với các từ khóa của java
    *   - Biến nên là danh từ, rõ ràng và có ý nghĩa
    *   - Quy tắc camelCase
    * */
    public static void main(String[] args) {
        //Comment 1 dòng
        /*Commnet nhiều dòng - Kết thúc câu lệnh ;*/
        //1. Khai báo các biến lưu dữ liệu sinh viên: Mã SV, tên, tuổi
        String studentId;
        String studentName;
        byte studentAge;
        //2. Khởi tạo giá trị mã sinh viên là SV001, tên là Nguyễn Văn A, tuổi 22
        studentId = "SV001";
        studentName = "Nguyễn Văn A";
        studentAge = 22;
        //3. Khai báo và khởi tạo giá trị cho giới tính, điểm sinh viên
        boolean sex = true;
        /*
        * Casting: chuyển đổi kiểu dữ liệu
        *   - Implicit (Ngầm định): Thấp --> cao
        *   - Explicit (Tường minh): Cao --> Thấp
        * */
//        float avgMark = (float)8.7;
        float avgMark = 8.7F;
//        float mark = 2;
        //4. Khai báo và khởi tạo giá trị các biến cùng kiểu dữ liệu
        float mark1 = 2.3F, mark2 = 3.8F, mark3 = 9.2F;
        //Khai báo biến sai
//        String Address;
//        int 4student_name;
//        boolean student(gender;
        /*
        * HẰNG SỐ:
        * 1. Quy tắc khai báo hằng số
        *   final Datatype CONSTANT_NAME = value;
        * 2. Đặc điểm: không thể thay đổi được giá trị
        * 3. Quy tắc đặt tên:
        *   - Viết hoa
        *   - Quy tắc snake
        * */
        final float MARK_PASS = 5F;
    }
}
