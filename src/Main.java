import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProductManager manager = new ProductManager();
        int choice = -1;

        while (choice != 0) {
            System.out.println("\n========= MENU QUAN LY CUA HANG =========");
            System.out.println("1. Cap nhat thong tin san pham");
            System.out.println("2. Hien thi danh sach san pham (sap xep theo gia)");
            System.out.println("3. Hien thi danh sach san pham (sap xep theo danh muc)");
            System.out.println("4. Tinh tong gia tri ton kho theo danh muc");
            System.out.println("5. Ap dung giam gia cho san pham");
            System.out.println("6. Dat hang");
            System.out.println("0. Thoat chuong trinh");
            System.out.println("==========================================");
            System.out.print("Moi ban chon chuc nang: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // bỏ dòng trống sau khi nhập số

            switch (choice) {
                case 1:
                    manager.updateProduct(scanner);
                    break;
                case 2:
                    manager.displayProducts("price");
                    break;
                case 3:
                    manager.displayProducts("category");
                    break;
                case 4:
                    manager.calculateInventoryValue();
                    break;
                case 5:
                    manager.applyDiscount(scanner);
                    break;
                case 6:
                    manager.createOrder(scanner);
                    break;
                case 0:
                    System.out.println("Cam on !");
                    break;
                default:
                    System.out.println("Lua chon khong hop le, vui long nhap lai.");
            }
        }

        scanner.close();
    }
}
