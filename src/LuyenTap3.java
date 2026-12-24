import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class LuyenTap3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> danhSach = new ArrayList<>();
        int chon = 0;

        while (chon != 6) {
            System.out.println("******************QUAN LY BIEN SO XE****************");
            System.out.println("1. Them cac bien so xe");
            System.out.println("2. Hien thi danh sach bien so xe");
            System.out.println("3. Tim kiem bien so xe");
            System.out.println("4. Tim bien so xe theo ma tinh");
            System.out.println("5. Sap xep bien so xe tang dan");
            System.out.println("6. Thoat");
            System.out.print("Lua chon cua ban: ");

            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    System.out.print("Muon them bao nhieu bien so? ");
                    int n = Integer.parseInt(sc.nextLine());

                    for (int i = 0; i < n; i++) {
                        System.out.print("Nhap bien so (VD 30F-123.45): ");
                        String bienSo = sc.nextLine().trim().toUpperCase();


                        if (bienSo.matches("^\\d{2}[A-Z]-\\d{3}\\.\\d{2}$")) {
                            danhSach.add(bienSo);
                            System.out.println("Da them!");
                        } else {
                            System.out.println("Sai dinh dang, khong them!");
                        }
                    }
                    break;

                case 2:
                    System.out.println("--- Danh sach bien so ---");
                    for (int i = 0; i < danhSach.size(); i++) {
                        System.out.println(danhSach.get(i));
                    }
                    break;

                case 3:
                    System.out.print("Nhap bien so can tim: ");
                    String canTim = sc.nextLine().trim().toUpperCase();

                    if (danhSach.contains(canTim)) {
                        System.out.println("Co bien so nay trong danh sach: " + canTim);
                    } else {
                        System.out.println("Khong tim thay!");
                    }
                    break;

                case 4:
                    System.out.print("Nhap ma tinh (VD 29, 30, 51, 16): ");
                    String maTinh = sc.nextLine().trim();

                    System.out.println("--- Ket qua ---");
                    for (int i = 0; i < danhSach.size(); i++) {
                        String bienSo = danhSach.get(i);
                        if (bienSo.startsWith(maTinh)) {
                            System.out.println(bienSo);
                        }
                    }
                    break;

                case 5:
                    Collections.sort(danhSach);
                    System.out.println("Da sap xep tang dan! Chon muc 2 de xem.");
                    break;

                case 6:
                    System.out.println("Thoat chuong trinh!");
                    break;

                default:
                    System.out.println("Chon sai, hay chon tu 1 den 6!");
                    break;
            }
        }

        sc.close();
    }
}
