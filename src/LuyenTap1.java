import java.util.Arrays;
import java.util.Scanner;

public class LuyenTap1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] diem = new double[0];
        int chon;

        do {
            System.out.println("\n--- QUẢN LÝ ĐIỂM SV ---");
            System.out.println("1. Nhập danh sách điểm");
            System.out.println("2. In danh sách điểm");
            System.out.println("3. Tính điểm trung bình");
            System.out.println("4. Tìm điểm cao nhất và thấp nhất");
            System.out.println("5. Đếm số SV đạt và trượt");
            System.out.println("6. Sắp xếp điểm tăng dần");
            System.out.println("7. Thống kê SV giỏi/xuất sắc");
            System.out.println("8. Thoát");
            System.out.print("Chọn: ");
            chon = sc.nextInt();

            if (chon == 1) {
                System.out.print("Nhập số lượng SV: ");
                int n = sc.nextInt();
                if (n <= 0) {
                    System.out.println("Số lượng phải lớn hơn 0.");
                    continue;
                }
                diem = new double[n];
                for (int i = 0; i < n; i++) {
                    System.out.print("Điểm SV " + (i + 1) + ": ");
                    diem[i] = sc.nextDouble();
                }
            } else if (chon >= 2 && chon <= 7 && diem.length == 0) {
                System.out.println("Chưa có dữ liệu, hãy chọn 1 trước.");
            } else if (chon == 2) {
                System.out.println("Danh sách: " + Arrays.toString(diem));
            } else if (chon == 3) {
                double tong = 0;
                for (double d : diem) tong += d;
                System.out.println("Trung bình: " + (tong / diem.length));
            } else if (chon == 4) {
                double min = diem[0], max = diem[0];
                for (double d : diem) {
                    if (d < min) min = d;
                    if (d > max) max = d;
                }
                System.out.println("Cao nhất: " + max + ", Thấp nhất: " + min);
            } else if (chon == 5) {
                int dat = 0, truot = 0;
                for (double d : diem) {
                    if (d >= 5) dat++;
                    else truot++;
                }
                System.out.println("Đạt: " + dat + ", Trượt: " + truot);
            } else if (chon == 6) {
                Arrays.sort(diem);
                System.out.println("Đã sắp xếp: " + Arrays.toString(diem));
            } else if (chon == 7) {
                int gioi = 0;
                for (double d : diem) {
                    if (d >= 8) gioi++;
                }
                System.out.println("Giỏi/Xuất sắc: " + gioi);
            } else if (chon == 8) {
                System.out.println("Tạm biệt.");
            } else {
                System.out.println("Chọn sai, thử lại.");
            }
        } while (chon != 8);

        sc.close();
    }
}
