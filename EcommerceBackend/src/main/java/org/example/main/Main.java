package org.example.main;

import org.example.model.Category;
import org.example.model.Product;
import org.example.manager.CategoryManager;
import org.example.manager.ProductManager;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CategoryManager catManager = new CategoryManager();
        ProductManager prodManager = new ProductManager();
        Scanner sc = new Scanner(System.in);
        int mainChoice;

        do {
            System.out.println("\n========================================");
            System.out.println("          HỆ THỐNG QUẢN LÝ GIAN HÀNG     ");
            System.out.println("========================================");
            System.out.println("1. QUẢN LÝ DANH MỤC NGÀNH HÀNG");
            System.out.println("2. QUẢN LÝ SẢN PHẨM");
            System.out.println("0. THOÁT CHƯƠNG TRÌNH");
            System.out.print("Mời bạn chọn phân hệ (0-2): ");
            mainChoice = inputInt(sc);

            switch (mainChoice) {
                case 1 -> {
                    int catChoice;
                    do {
                        System.out.println("\n--- [MENU] QUẢN LÝ DANH MỤC NGÀNH HÀNG ---");
                        System.out.println("1. Xem danh sách danh mục");
                        System.out.println("2. Thêm mới danh mục");
                        System.out.println("3. Cập nhật danh mục");
                        System.out.println("4. Xóa danh mục");
                        System.out.println("0. Quay lại Menu chính");
                        System.out.print("Chọn chức năng (0-4): ");
                        catChoice = inputInt(sc);

                        switch (catChoice) {
                            case 1 -> catManager.displayAll();
                            case 2 -> {
                                System.out.print("Nhập tên danh mục: "); String name = sc.nextLine();
                                System.out.print("Nhập mô tả: "); String desc = sc.nextLine();
                                catManager.createCategory(new Category(0, name, desc));
                            }
                            case 3 -> {
                                System.out.print("Nhập ID danh mục cần sửa: ");
                                int id = inputInt(sc);
                                if (!catManager.checkIdExists(id)) {
                                    System.out.println("Lỗi: Không tìm thấy danh mục có ID = " + id);
                                    continue;
                                }
                                System.out.print("Tên mới: "); String name = sc.nextLine();
                                System.out.print("Mô tả mới: "); String desc = sc.nextLine();
                                catManager.editCategory(new Category(id, name, desc));
                            }
                            case 4 -> {
                                System.out.print("Nhập ID danh mục cần xóa: ");
                                int id = inputInt(sc);
                                catManager.removeCategory(id);
                            }
                        }
                    } while (catChoice != 0);
                }

                case 2 -> {
                    int prodChoice;
                    do {
                        System.out.println("\n--- [MENU] QUẢN LÝ SẢN PHẨM ---");
                        System.out.println("1. Xem danh sách sản phẩm");
                        System.out.println("2. Thêm mới sản phẩm");
                        System.out.println("3. Cập nhật sản phẩm (Giá, số lượng...)");
                        System.out.println("4. Xóa sản phẩm");
                        System.out.println("5. Tìm kiếm & Lọc sản phẩm");
                        System.out.println("0. Quay lại Menu chính");
                        System.out.print("Chọn chức năng (0-5): ");
                        prodChoice = inputInt(sc);

                        switch (prodChoice) {
                            case 1 -> prodManager.displayAll();
                            case 2 -> {
                                System.out.print("Tên sản phẩm: ");
                                String name = sc.nextLine();
                                // ĐÃ SỬA: Chặn để trống VÀ chặn nhập toàn số
                                while(name.trim().isEmpty() || isAllNumbers(name)) {
                                    if (name.trim().isEmpty()) {
                                        System.out.print("Tên không được để trống, nhập lại: ");
                                    } else {
                                        System.out.print("Tên sản phẩm không được chỉ chứa số, nhập lại: ");
                                    }
                                    name = sc.nextLine();
                                }
                                double price;
                                while (true) {
                                    System.out.print("Giá bán: ");
                                    price = inputDouble(sc);
                                    if (price > 0) break;
                                    else System.out.println("Giá bán phải lớn hơn 0! Vui lòng nhập lại.");
                                }

                                // Số lượng kho: Chặn nhập chữ và phải > 0
                                int qty;
                                while (true) {
                                    System.out.print("Số lượng kho: ");
                                    qty = inputInt(sc);
                                    if (qty > 0) break;
                                    else System.out.println("Số lượng phải lớn hơn 0! Vui lòng nhập lại.");
                                }
                                int catId;
                                while (true) {
                                    System.out.print("Nhập mã danh mục (Category ID): ");
                                    catId = inputInt(sc);
                                    if (catManager.checkIdExists(catId)) break;
                                    else System.out.println("Mã danh mục không tồn tại! Vui lòng nhập lại.");
                                }
                                prodManager.createProduct(new Product(0, name, price, qty, catId));
                            }
                            case 3 -> {
                                System.out.print("Nhập ID sản phẩm cần sửa: ");
                                int id = inputInt(sc);
                                if (!prodManager.checkIdExists(id)) {
                                    System.out.println("Lỗi: Không tìm thấy sản phẩm có ID = " + id + " để cập nhật!");
                                    continue;
                                }
                                System.out.print("Tên mới: "); String name = sc.nextLine();
                                System.out.print("Giá mới: "); double price = inputDouble(sc);
                                System.out.print("Số lượng mới: "); int qty = inputInt(sc);
                                int catId;
                                while (true) {
                                    System.out.print("Nhập mã danh mục mới (Category ID): ");
                                    catId = inputInt(sc);
                                    if (catManager.checkIdExists(catId)) break;
                                    else System.out.println("Mã danh mục không tồn tại! Vui lòng nhập lại.");
                                }
                                prodManager.editProduct(new Product(id, name, price, qty, catId));
                            }
                            case 4 -> {
                                System.out.print("Nhập ID sản phẩm cần xóa: ");
                                int id = inputInt(sc);
                                prodManager.removeProduct(id);
                            }
                            case 5 -> {
                                int filterChoice;
                                do {
                                    System.out.println("\n--- CHỌN CHẾ ĐỘ LỌC ---");
                                    System.out.println("1. Tìm kiếm theo tên sản phẩm");
                                    System.out.println("2. Lọc theo khoảng giá");
                                    System.out.println("3. Lọc theo danh mục sản phẩm");
                                    System.out.println("0. Trở về Menu Quản lý sản phẩm");
                                    System.out.print("Lựa chọn (0-3): ");
                                    filterChoice = inputInt(sc);

                                    switch (filterChoice) {
                                        case 1 -> {
                                            System.out.print("Nhập từ khóa tên sản phẩm: ");
                                            prodManager.searchProductsByName(sc.nextLine());
                                        }
                                        case 2 -> {
                                            System.out.print("Giá tối thiểu: "); double min = inputDouble(sc);
                                            System.out.print("Giá tối đa: "); double max = inputDouble(sc);
                                            prodManager.filterProductsByPrice(min, max);
                                        }
                                        case 3 -> {
                                            int catId;
                                            while (true) {
                                                System.out.print("Nhập ID danh mục để lọc: ");
                                                catId = inputInt(sc);
                                                if (catManager.checkIdExists(catId)) break;
                                                else System.out.println("ID danh mục không tồn tại! Nhập lại.");
                                            }
                                            prodManager.filterProductsByCategory(catId);
                                        }
                                    }
                                } while (filterChoice != 0);
                            }
                        }
                    } while (prodChoice != 0);
                }
                case 0 -> System.out.println("Đã thoát hệ thống. Tạm biệt!");
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (mainChoice != 0);
        sc.close();
    }

    // --- CÁC HÀM BỔ SUNG ĐỂ CHẶN LỖI ---

    // MỚI: Hàm kiểm tra chuỗi có phải chỉ chứa số hay không
    private static boolean isAllNumbers(String str) {
        return str.trim().matches("-?\\d+(\\.\\d+)?");
    }

    private static int inputInt(Scanner sc) {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.print("Lỗi! Vui lòng nhập số nguyên: ");
            }
        }
    }

    private static double inputDouble(Scanner sc) {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine());
            } catch (Exception e) {
                System.out.print("Lỗi! Vui lòng nhập số thực (VD: 15.5): ");
            }
        }
    }
}