package rc.presentation;

import rc.business.CustomerBusiness;

import java.util.Scanner;

public class CustomerManagement {
    Scanner sc = new Scanner(System.in);
    do {
        System.out.println("**********QUẢN LÝ KHÁCH HÀNG*********");
        System.out.println("1. Hiển thị danh sách toàn bộ khách hàng");
        System.out.println("2. Thêm mới khách hàng");
        System.out.println("3. Cập nhật thông tin khách hàng theo mã");
        System.out.println("4. Xóa khách hàng theo mã");
        System.out.println("5. Tìm kiếm khách hàng theo tên");
        System.out.println("6. Lọc khách hàng theo loại");
        System.out.println("7. Sắp xếp khách hàng theo tên tăng dần");
        System.out.println("8. Thoát");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                break;

            case 2:

                break;
        }
    }


}
