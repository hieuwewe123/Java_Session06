import java.util.*;

public class QuanLyDiem{
    private static double[] diemSinhVien = null; // Mảng lưu điểm, ban đầu null
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            hienThiMenu();
            System.out.print("Lựa chọn của bạn: ");
            int chon = scanner.nextInt();

            switch (chon) {
                case 1:
                    nhapDanhSachDiem();
                    break;
                case 2:
                    inDanhSachDiem();
                    break;
                case 3:
                    tinhDiemTrungBinh();
                    break;
                case 4:
                    timDiemCaoNhatVaThapNhat();
                    break;
                case 5:
                    demSoLuongSinhVienDatVaTruot();
                    break;
                case 6:
                    sapXepDiemTangDan();
                    break;
                case 7:
                    thongKeSinhVienGioiVaXuatSac();
                    break;
                case 8:
                    System.out.println("Thoát chương trình. Tạm biệt!");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn lại.");
            }

            System.out.println("\nNhấn Enter để tiếp tục...");
            scanner.nextLine(); // consume newline còn lại
            scanner.nextLine();
        }
    }

    private static void hienThiMenu() {
        System.out.println("************************QUẢN LÝ ĐIỂM SV************************");
        System.out.println("1. Nhập danh sách điểm sinh viên");
        System.out.println("2. In danh sách điểm");
        System.out.println("3. Tính điểm trung bình của các sinh viên");
        System.out.println("4. Tìm điểm cao nhất và thấp nhất");
        System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
        System.out.println("6. Sắp xếp điểm tăng dần");
        System.out.println("7. Thống kê số lượng sinh viên giỏi và xuất sắc");
        System.out.println("8. Thoát");
    }

    // 1. Nhập danh sách điểm
    private static void nhapDanhSachDiem() {
        System.out.print("Nhập số lượng sinh viên: ");
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Số lượng sinh viên phải lớn hơn 0!");
            return;
        }

        diemSinhVien = new double[n];

        System.out.println("Nhập điểm cho từng sinh viên (từ 0 đến 10):");
        for (int i = 0; i < n; i++) {
            do {
                System.out.print("Sinh viên " + (i + 1) + ": ");
                diemSinhVien[i] = scanner.nextDouble();
                if (diemSinhVien[i] < 0 || diemSinhVien[i] > 10) {
                    System.out.println("Điểm không hợp lệ! Vui lòng nhập lại (0-10).");
                }
            } while (diemSinhVien[i] < 0 || diemSinhVien[i] > 10);
        }
        System.out.println("Nhập danh sách điểm thành công!");
    }

    // 2. In danh sách điểm
    private static void inDanhSachDiem() {
        if (diemSinhVien == null || diemSinhVien.length == 0) {
            System.out.println("Chưa có dữ liệu điểm sinh viên!");
            return;
        }
        System.out.println("Danh sách điểm sinh viên:");
        for (int i = 0; i < diemSinhVien.length; i++) {
            System.out.printf("Sinh viên %d: %.2f\n", i + 1, diemSinhVien[i]);
        }
    }

    // 3. Tính điểm trung bình
    private static void tinhDiemTrungBinh() {
        if (diemSinhVien == null || diemSinhVien.length == 0) {
            System.out.println("Chưa có dữ liệu điểm sinh viên!");
            return;
        }
        double tong = 0;
        for (double diem : diemSinhVien) {
            tong += diem;
        }
        double tb = tong / diemSinhVien.length;
        System.out.printf("Điểm trung bình của lớp: %.2f\n", tb);
    }

    // 4. Tìm điểm cao nhất và thấp nhất
    private static void timDiemCaoNhatVaThapNhat() {
        if (diemSinhVien == null || diemSinhVien.length == 0) {
            System.out.println("Chưa có dữ liệu điểm sinh viên!");
            return;
        }
        double max = diemSinhVien[0];
        double min = diemSinhVien[0];

        for (double diem : diemSinhVien) {
            if (diem > max) max = diem;
            if (diem < min) min = diem;
        }

        System.out.printf("Điểm cao nhất: %.2f\n", max);
        System.out.printf("Điểm thấp nhất: %.2f\n", min);
    }

    // 5. Đếm số lượng đạt và trượt
    private static void demSoLuongSinhVienDatVaTruot() {
        if (diemSinhVien == null || diemSinhVien.length == 0) {
            System.out.println("Chưa có dữ liệu điểm sinh viên!");
            return;
        }
        int dat = 0, truot = 0;
        for (double diem : diemSinhVien) {
            if (diem >= 5) dat++;
            else truot++;
        }
        System.out.println("Số sinh viên đạt: " + dat);
        System.out.println("Số sinh viên trượt: " + truot);
    }

    // 6. Sắp xếp điểm tăng dần (sử dụng thuật toán nổi bọt - Bubble Sort)
    private static void sapXepDiemTangDan() {
        if (diemSinhVien == null || diemSinhVien.length == 0) {
            System.out.println("Chưa có dữ liệu điểm sinh viên!");
            return;
        }
        // Sắp xếp bằng Bubble Sort
        for (int i = 0; i < diemSinhVien.length - 1; i++) {
            for (int j = 0; j < diemSinhVien.length - i - 1; j++) {
                if (diemSinhVien[j] > diemSinhVien[j + 1]) {
                    double temp = diemSinhVien[j];
                    diemSinhVien[j] = diemSinhVien[j + 1];
                    diemSinhVien[j + 1] = temp;
                }
            }
        }
        System.out.println("Đã sắp xếp điểm tăng dần!");
        inDanhSachDiem();
    }

    // 7. Thống kê sinh viên giỏi và xuất sắc (điểm >= 8)
    private static void thongKeSinhVienGioiVaXuatSac() {
        if (diemSinhVien == null || diemSinhVien.length == 0) {
            System.out.println("Chưa có dữ liệu điểm sinh viên!");
            return;
        }
        int count = 0;
        System.out.println("Danh sách sinh viên giỏi và xuất sắc (điểm >= 8):");
        for (int i = 0; i < diemSinhVien.length; i++) {
            if (diemSinhVien[i] >= 8) {
                System.out.printf("Sinh viên %d: %.2f\n", i + 1, diemSinhVien[i]);
                count++;
            }
        }
        if (count == 0) {
            System.out.println("Không có sinh viên nào đạt loại giỏi/xuất sắc.");
        } else {
            System.out.println("Tổng số sinh viên giỏi và xuất sắc: " + count);
        }
    }
}