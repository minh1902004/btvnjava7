package day7.btvn;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaiKhoan tk = new TaiKhoan("admin", "123");
        ArrayList<PhuongTien> danhSach = new ArrayList<>();
        System.out.print("Nhap username: ");
        String user = sc.nextLine();
        System.out.print("Nhap password: ");
        String pass = sc.nextLine();
        if (!tk.kiemTraDangNhap(user, pass)) {
            System.out.println("Dang nhap that bai!");
            return;
        }
        System.out.println("Dang nhap thanh cong!\n");
        int chon;
        do {
            System.out.println("===== MENU =====");
            System.out.println("1. Them phuong tien giao thong");
            System.out.println("2. Hien thi tat ca phuong tien");
            System.out.println("3. Tim theo so xe");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1:
                    System.out.println("Chon loai: 1.Oto  2.Xemay  3.Xetai");
                    int loai = Integer.parseInt(sc.nextLine());
                    System.out.print("So xe: ");
                    String soXe = sc.nextLine();
                    System.out.print("Nha san xuat: ");
                    String nsx = sc.nextLine();
                    System.out.print("Nam san xuat: ");
                    int nam = Integer.parseInt(sc.nextLine());
                    System.out.print("Mau xe: ");
                    String mau = sc.nextLine();
                    System.out.print("CMND chu xe: ");
                    String cmnd = sc.nextLine();
                    System.out.print("Ho ten chu xe: ");
                    String hoten = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    ChuXe cx = new ChuXe(cmnd, hoten, email);
                    if (loai == 1) {
                        System.out.print("So cho ngoi: ");
                        int cho = Integer.parseInt(sc.nextLine());
                        System.out.print("Kieu dong co: ");
                        String kieu = sc.nextLine();
                        danhSach.add(new OTo(soXe, nsx, nam, mau, cx, cho, kieu));
                    } else if (loai == 2) {
                        System.out.print("Cong suat: ");
                        double cs = Double.parseDouble(sc.nextLine());
                        danhSach.add(new XeMay(soXe, nsx, nam, mau, cx, cs));
                    } else {
                        System.out.print("Trong tai: ");
                        double tt = Double.parseDouble(sc.nextLine());
                        danhSach.add(new XeTai(soXe, nsx, nam, mau, cx, tt));
                    }
                    System.out.println("Da them thanh cong!\n");
                    break;
                case 2:
                    for (PhuongTien p : danhSach) System.out.println(p);
                    break;
                case 3:
                    System.out.print("Nhap so xe can tim: ");
                    String tim = sc.nextLine();
                    for (PhuongTien p : danhSach)
                        if (p.getSoXe().equalsIgnoreCase(tim)) System.out.println(p);
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh...");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }
}