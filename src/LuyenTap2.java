import java.util.Scanner;

public class LuyenTap2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String hoTen = "";
        String email = "";
        String soDienThoai = "";
        String matKhau = "";

        int chon = 0;

        while (chon != 5) {
            System.out.println("******************QUAN LY NGUOI DUNG****************");
            System.out.println("1. Nhap thong tin nguoi dung");
            System.out.println("2. Chuan hoa ho ten");
            System.out.println("3. Kiem tra email hop le");
            System.out.println("4. Kiem tra so dien thoai hop le");
            System.out.println("5. Thoat");
            System.out.print("Lua chon cua ban: ");

            String dongNhap = sc.nextLine().trim();
            if (!dongNhap.matches("\\d+")) {
                System.out.println("Vui long nhap so tu 1 den 5!");
                continue;
            }
            chon = Integer.parseInt(dongNhap);

            switch (chon) {
                case 1:
                    System.out.print("Nhap ho va ten: ");
                    hoTen = sc.nextLine();
                    System.out.print("Nhap email: ");
                    email = sc.nextLine().trim();
                    System.out.print("Nhap so dien thoai: ");
                    soDienThoai = sc.nextLine().trim();
                    System.out.print("Nhap mat khau: ");
                    matKhau = sc.nextLine();

                    StringBuffer thongBao = new StringBuffer();
                    thongBao.append("Da luu: ").append(hoTen)
                            .append(" | Email: ").append(email)
                            .append(" | SDT: ").append(soDienThoai);
                    System.out.println(thongBao.toString());
                    break;

                case 2:
                    hoTen = chuanHoaTen(hoTen);
                    System.out.println("Ten sau chuan hoa: " + hoTen);
                    break;

                case 3:
                    String regexEmail = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
                    if (email.matches(regexEmail)) {
                        System.out.println("Email hop le.");
                    } else {
                        System.out.println("Email KHONG hop le.");
                    }
                    break;

                case 4:
                    String regexSdt = "^(03|05|07|08|09)\\d{8}$";
                    if (soDienThoai.matches(regexSdt)) {
                        System.out.println("So dien thoai hop le.");
                    } else {
                        System.out.println("So dien thoai KHONG hop le.");
                    }
                    break;

                case 5:
                    System.out.println("Tam biet!");
                    break;

                default:
                    System.out.println("Lua chon khong hop le!");
                    break;
            }
        }

        sc.close();
    }

    public static String chuanHoaTen(String ten) {
        if (ten == null || ten.trim().isEmpty()) {
            return "";
        }
        String[] tu = ten.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < tu.length; i++) {
            String chu = tu[i].toLowerCase();
            sb.append(Character.toUpperCase(chu.charAt(0)));
            sb.append(chu.substring(1));
            if (i < tu.length - 1) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }
}
