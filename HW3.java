import java.util.Scanner;

public class HW3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] dsBienSo = new String[100];
        int soLuong = 0;
        int luaChon;

        do {
            System.out.println("\n**************** QUẢN LÝ BIỂN SỐ XE ****************");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            luaChon = Integer.parseInt(sc.nextLine());

            switch (luaChon) {
                case 1:
                    System.out.print("Nhập số lượng biển số muốn thêm: ");
                    int n = Integer.parseInt(sc.nextLine());
                    for (int i = 0; i < n; i++) {
                        if (soLuong < dsBienSo.length) {
                            System.out.print("Nhập biển số thứ " + (soLuong + 1) + " (VD: 30F-123.45): ");
                            dsBienSo[soLuong] = sc.nextLine().toUpperCase();
                            soLuong++;
                        } else {
                            System.out.println("Bộ nhớ đầy, không thể thêm tiếp!");
                            break;
                        }
                    }
                    break;

                case 2:
                    System.out.println("--- Danh sách biển số xe ---");
                    if (soLuong == 0) System.out.println("Danh sách trống.");
                    for (int i = 0; i < soLuong; i++) {
                        System.out.println(dsBienSo[i]);
                    }
                    break;

                case 3:
                    System.out.print("Nhập biển số chính xác cần tìm: ");
                    String timBS = sc.nextLine().toUpperCase();
                    boolean timThay = false;
                    for (int i = 0; i < soLuong; i++) {
                        if (dsBienSo[i].equals(timBS)) {
                            System.out.println("Tìm thấy biển số: " + timBS + " tại vị trí " + (i + 1));
                            timThay = true;
                            break;
                        }
                    }
                    if (!timThay) System.out.println("Không tìm thấy biển số này.");
                    break;

                case 4:
                    System.out.print("Nhập mã tỉnh cần tìm (VD: 29, 30...): ");
                    String maTinh = sc.nextLine();
                    System.out.println("--- Các biển số thuộc mã tỉnh " + maTinh + " ---");
                    boolean foundTỉnh = false;
                    for (int i = 0; i < soLuong; i++) {
                        if (dsBienSo[i].startsWith(maTinh)) {
                            System.out.println(dsBienSo[i]);
                            foundTỉnh = true;
                        }
                    }
                    if (!foundTỉnh) System.out.println("Không có biển số nào thuộc tỉnh này.");
                    break;

                case 5:
                    for (int i = 0; i < soLuong - 1; i++) {
                        for (int j = 0; j < soLuong - i - 1; j++) {
                            if (dsBienSo[j].compareTo(dsBienSo[j + 1]) > 0) {
                                String temp = dsBienSo[j];
                                dsBienSo[j] = dsBienSo[j + 1];
                                dsBienSo[j + 1] = temp;
                            }
                        }
                    }
                    System.out.println("Đã sắp xếp danh sách tăng dần.");
                    break;

                case 6:
                    System.out.println("Chương trình kết thúc.");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (luaChon != 6);
    }
}
