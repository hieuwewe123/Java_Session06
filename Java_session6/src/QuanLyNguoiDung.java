import java.util.*;
import java.util.regex.*;

public class QuanLyNguoiDung {
    private static class User {
        String hoTen;
        String email;
        String dienThoai;
        String matKhau;

        public User(String hoTen, String email, String dienThoai, String matKhau) {
            this.hoTen = hoTen;
            this.email = email;
            this.dienThoai = dienThoai;
            this.matKhau = matKhau;
        }

        @Override
        public String toString() {
            return "Họ tên: " + hoTen + "\n" +
                    "Email: " + email + "\n" +
                    "Điện thoại: " + dienThoai + "\n" +
                    "Mật khẩu: " + "***" + "\n";
        }
    }

    private static ArrayList<User> danhSachNguoiDung = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    // Regex patterns
    private static final String REGEX_EMAIL = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
    private static final String REGEX_DIENTHOAI = "^0[3|5|7|8|9]\\d{8}$";
    private static final String REGEX_MATKHAU = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";

    public static void main(String[] args) {
        while (true) {
            hienThiMenu();
            System.out.print("Lựa chọn của bạn: ");
            int chon = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (chon) {
                case 1:
                    nhapThongTinNguoiDung();
                    break;
                case 2:
                    chuanHoaHoTen();
                    break;
                case 3:
                    kiemTraEmail();
                    break;
                case 4:
                    kiemTraSoDienThoai();
                    break;
                case 5:
                    kiemTraMatKhau();
                    break;
                case 6:
                    System.out.println("Thoát chương trình. Tạm biệt!");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn lại.");
            }
            System.out.println("\nNhấn Enter để tiếp tục...");
            scanner.nextLine();
        }
    }

    private static void hienThiMenu() {
        System.out.println("************************ QUẢN LÝ NGƯỜI DÙNG ************************");
        System.out.println("1. Nhập thông tin người dùng");
        System.out.println("2. Chuẩn hóa họ tên");
        System.out.println("3. Kiểm tra email hợp lệ");
        System.out.println("4. Kiểm tra số điện thoại hợp lệ");
        System.out.println("5. Kiểm tra mật khẩu hợp lệ");
        System.out.println("6. Thoát");
    }

    // Chức năng 1: Nhập thông tin người dùng (với validate đầy đủ)
    private static void nhapThongTinNguoiDung() {
        System.out.println("--- Nhập thông tin người dùng mới ---");

        // Nhập và chuẩn hóa họ tên
        System.out.print("Nhập họ và tên: ");
        String hoTen = chuanHoaTen(scanner.nextLine().trim());

        // Nhập và kiểm tra email
        String email;
        do {
            System.out.print("Nhập email: ");
            email = scanner.nextLine().trim();
        } while (!isEmailHopLe(email));

        // Nhập và kiểm tra điện thoại
        String dienThoai;
        do {
            System.out.print("Nhập số điện thoại: ");
            dienThoai = scanner.nextLine().trim();
        } while (!isDienThoaiHopLe(dienThoai));

        // Nhập và kiểm tra mật khẩu
        String matKhau;
        do {
            System.out.print("Nhập mật khẩu: ");
            matKhau = scanner.nextLine();
        } while (!isMatKhauHopLe(matKhau));

        // Kiểm tra trùng email
        for (User u : danhSachNguoiDung) {
            if (u.email.equalsIgnoreCase(email)) {
                System.out.println("Email đã tồn tại trong hệ thống!");
                return;
            }
        }

        User user = new User(hoTen, email, dienThoai, matKhau);
        danhSachNguoiDung.add(user);
        System.out.println("Thêm người dùng thành công!\n" + user);
    }

    // Chức năng 2: Chuẩn hóa họ tên (riêng biệt)
    private static void chuanHoaHoTen() {
        System.out.print("Nhập họ và tên cần chuẩn hóa: ");
        String ten = scanner.nextLine().trim();
        String tenChuanHoa = chuanHoaTen(ten);
        System.out.println("Họ tên sau khi chuẩn hóa: " + tenChuanHoa);
    }

    // Hàm chuẩn hóa tên: Viết hoa chữ cái đầu mỗi từ
    private static String chuanHoaTen(String ten) {
        if (ten.isEmpty()) return ten;
        String[] words = ten.toLowerCase().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                sb.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1))
                        .append(" ");
            }
        }
        return sb.toString().trim();
    }

    // Chức năng 3: Kiểm tra email riêng biệt
    private static void kiemTraEmail() {
        System.out.print("Nhập email cần kiểm tra: ");
        String email = scanner.nextLine().trim();
        if (isEmailHopLe(email)) {
            System.out.println("Email hợp lệ!");
        } else {
            System.out.println("Email không hợp lệ!");
        }
    }

    // Chức năng 4: Kiểm tra số điện thoại riêng biệt
    private static void kiemTraSoDienThoai() {
        System.out.print("Nhập số điện thoại cần kiểm tra: ");
        String dt = scanner.nextLine().trim();
        if (isDienThoaiHopLe(dt)) {
            System.out.println("Số điện thoại hợp lệ!");
        } else {
            System.out.println("Số điện thoại không hợp lệ! (Phải có 10 số, bắt đầu bằng 03,05,07,08,09)");
        }
    }

    // Chức năng 5: Kiểm tra mật khẩu riêng biệt
    private static void kiemTraMatKhau() {
        System.out.print("Nhập mật khẩu cần kiểm tra: ");
        String mk = scanner.nextLine();
        if (isMatKhauHopLe(mk)) {
            System.out.println("Mật khẩu hợp lệ và mạnh!");
        } else {
            System.out.println("Mật khẩu không hợp lệ!");
            System.out.println("Yêu cầu: ít nhất 8 ký tự, có chữ hoa, chữ thường, số và ký tự đặc biệt (@$!%*?&)");
        }
    }

    // Các hàm validate bằng Regex
    private static boolean isEmailHopLe(String email) {
        return Pattern.matches(REGEX_EMAIL, email);
    }

    private static boolean isDienThoaiHopLe(String dt) {
        return Pattern.matches(REGEX_DIENTHOAI, dt);
    }

    private static boolean isMatKhauHopLe(String mk) {
        return Pattern.matches(REGEX_MATKHAU, mk);
    }
}