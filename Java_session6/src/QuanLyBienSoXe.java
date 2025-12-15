import java.util.*;
import java.util.regex.*;

public class QuanLyBienSoXe {
    private static ArrayList<String> danhSachBienSo = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    // Regex kiểm tra định dạng biển số: XXL-YYY.ZZ (X: số, L: chữ cái, Y: số, Z: số)
    private static final String REGEX_BIEN_SO = "^\\d{2}[A-Z]-\\d{3}\\.\\d{2}$";

    // Map từ mã tỉnh (String) đến tên tỉnh (dùng để hiển thị khi tìm theo mã tỉnh)
    private static final Map<String, String> MA_TINH = new HashMap<>();
    static {
        MA_TINH.put("11", "Cao Bằng");
        MA_TINH.put("12", "Lạng Sơn");
        MA_TINH.put("14", "Quảng Ninh");
        MA_TINH.put("15", "Hải Phòng");
        MA_TINH.put("16", "Hải Phòng");
        MA_TINH.put("17", "Thái Bình");
        MA_TINH.put("18", "Nam Định");
        MA_TINH.put("19", "Phú Thọ");
        MA_TINH.put("20", "Thái Nguyên");
        MA_TINH.put("21", "Yên Bái");
        MA_TINH.put("22", "Tuyên Quang");
        MA_TINH.put("23", "Lào Cai");
        MA_TINH.put("24", "Lào Cai");
        MA_TINH.put("25", "Phú Thọ");
        MA_TINH.put("26", "Sơn La");
        MA_TINH.put("27", "Điện Biên");
        MA_TINH.put("28", "Lai Châu");
        MA_TINH.put("29", "Hà Nội");
        MA_TINH.put("30", "Hà Nội");
        MA_TINH.put("31", "Hà Nội");
        MA_TINH.put("32", "Hà Nội");
        MA_TINH.put("33", "Hà Nội");
        MA_TINH.put("34", "Hải Dương");
        MA_TINH.put("35", "Hải Dương");
        MA_TINH.put("36", "Thanh Hóa");
        MA_TINH.put("37", "Nghệ An");
        MA_TINH.put("38", "Hà Tĩnh");
        MA_TINH.put("40", "Hà Nội");
        MA_TINH.put("41", "TP. Hồ Chí Minh");
        // ... (có thể bổ sung đầy đủ các mã khác nếu cần)
        MA_TINH.put("43", "Đà Nẵng");
        MA_TINH.put("50", "TP. Hồ Chí Minh");
        MA_TINH.put("51", "TP. Hồ Chí Minh");
        MA_TINH.put("52", "TP. Hồ Chí Minh");
        // Thêm các mã khác tương tự
        MA_TINH.put("16", "Thái Bình"); // ví dụ trong đề bài
    }

    public static void main(String[] args) {
        while (true) {
            hienThiMenu();
            System.out.print("Lựa chọn của bạn: ");
            int chon = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (chon) {
                case 1:
                    themBienSo();
                    break;
                case 2:
                    hienThiDanhSach();
                    break;
                case 3:
                    timKiemBienSo();
                    break;
                case 4:
                    timBienSoTheoMaTinh();
                    break;
                case 5:
                    sapXepTangDan();
                    break;
                case 6:
                    System.out.println("Thoát chương trình. Tạm biệt!");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn lại.");
            }
            System.out.println("Nhấn Enter để tiếp tục...");
            scanner.nextLine();
        }
    }

    private static void hienThiMenu() {
        System.out.println("************************ QUẢN LÝ BIỂN SỐ XE ************************");
        System.out.println("1. Thêm các biển số xe");
        System.out.println("2. Hiển thị danh sách biển số xe");
        System.out.println("3. Tìm kiếm biển số xe");
        System.out.println("4. Tìm biển số xe theo mã tỉnh");
        System.out.println("5. Sắp xếp biển số xe tăng dần");
        System.out.println("6. Thoát");
    }

    private static void themBienSo() {
        System.out.print("Nhập biển số xe (định dạng XXL-YYY.ZZ, ví dụ 30F-123.45): ");
        String bienSo = scanner.nextLine().trim().toUpperCase();

        Pattern pattern = Pattern.compile(REGEX_BIEN_SO);
        if (!pattern.matcher(bienSo).matches()) {
            System.out.println("Biển số không đúng định dạng!");
            return;
        }

        if (danhSachBienSo.contains(bienSo)) {
            System.out.println("Biển số đã tồn tại!");
            return;
        }

        danhSachBienSo.add(bienSo);
        System.out.println("Thêm biển số thành công!");
    }

    private static void hienThiDanhSach() {
        if (danhSachBienSo.isEmpty()) {
            System.out.println("Danh sách biển số xe trống!");
            return;
        }
        System.out.println("Danh sách biển số xe:");
        for (String bs : danhSachBienSo) {
            System.out.println(bs);
        }
    }

    private static void timKiemBienSo() {
        System.out.print("Nhập biển số xe cần tìm: ");
        String bienSo = scanner.nextLine().trim().toUpperCase();

        if (danhSachBienSo.contains(bienSo)) {
            System.out.println("Tìm thấy biển số: " + bienSo);
        } else {
            System.out.println("Không tìm thấy biển số!");
        }
    }

    private static void timBienSoTheoMaTinh() {
        System.out.print("Nhập mã tỉnh (2 chữ số, ví dụ 30 cho Hà Nội): ");
        String maTinh = scanner.nextLine().trim();

        if (maTinh.length() != 2 || !maTinh.matches("\\d{2}")) {
            System.out.println("Mã tỉnh không hợp lệ!");
            return;
        }

        String tenTinh = MA_TINH.getOrDefault(maTinh, "Không xác định");
        System.out.println("Biển số xe thuộc tỉnh: " + tenTinh + " (mã " + maTinh + ")");

        boolean timThay = false;
        for (String bs : danhSachBienSo) {
            if (bs.startsWith(maTinh)) {
                System.out.println(bs);
                timThay = true;
            }
        }

        if (!timThay) {
            System.out.println("Không có biển số nào thuộc mã tỉnh này.");
        }
    }

    private static void sapXepTangDan() {
        if (danhSachBienSo.isEmpty()) {
            System.out.println("Danh sách trống, không cần sắp xếp!");
            return;
        }

        Collections.sort(danhSachBienSo);
        System.out.println("Đã sắp xếp biển số xe tăng dần!");
        hienThiDanhSach();
    }
}