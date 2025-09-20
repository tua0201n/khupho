import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc_2138 = new Scanner(System.in);
        KhuPho khuPho_2138 = new KhuPho();

        khuPho_2138.nhapHoDan_2138(sc_2138);

        System.out.print("\nNhập năm hiện tại để kiểm tra tuổi: ");
        int namHienTai_2138 = sc_2138.nextInt();

        System.out.println("\n📌 Các hộ dân có người mừng thượng thọ (>=80 tuổi):");
        khuPho_2138.hienThiHoDanCoNguoiTren80_2138(namHienTai_2138);

        sc_2138.close();
    }
}