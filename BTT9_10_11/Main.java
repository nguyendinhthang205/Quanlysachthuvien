import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sach> danhSachSach = new ArrayList<>();

        System.out.print("Nhap so luong sach can quan ly: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Nhap thong tin cuon sach thu " + (i + 1) + " ---");
            System.out.print("Chon loai sach (1 - Sach Giao Khoa, 2 - Sach Tham Khao): ");
            int loai = Integer.parseInt(sc.nextLine());

            Sach s;
            if (loai == 1) {
                s = new SachGiaoKhoa();
            } else {
                s = new SachThamKhao();
            }
            s.nhap(sc);
            danhSachSach.add(s);
        }

        // Hiển thị danh sách sách đã nhập
        System.out.println("\n================ DANH SACH SACH TRONG THU VIEN ================");
        for (Sach s : danhSachSach) {
            s.xuat();
        }

        // Yêu cầu 3: Tính tổng tiền của tất cả các cuốn sách có trong thư viện
        double tongTienThuVien = 0;
        for (Sach s : danhSachSach) {
            tongTienThuVien += s.tinhThanhTien();
        }

        System.out.println("===============================================================");
        System.out.printf("TONG TIEN TAT CA SACH TRONG THU VIEN: %.0f VND\n", tongTienThuVien);

        sc.close();
    }
}