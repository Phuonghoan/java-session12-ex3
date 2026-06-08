import java.util.ArrayList;
import java.util.Scanner;

interface IPromotion {
    void applyDiscount(double percentage);
}

abstract class Drink implements IPromotion {
    private int id;
    private String name;
    private double price;

    public Drink(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    public abstract void prepare();

    @Override
    public void applyDiscount(double percentage) {
        if (percentage > 0 && percentage <= 100) {
            price = price - (price * percentage / 100);
        }
    }

    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Tên đồ uống: " + name);
        System.out.printf("Giá: %.0f VND\n", price);
    }
}

class Coffee extends Drink {
    public Coffee(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void prepare() {
        System.out.println("Pha bằng máy");
    }

    @Override
    public void displayInfo() {
        System.out.println("Loại: Cà phê");
        super.displayInfo();
        System.out.print("Cách pha chế: ");
        prepare();
    }
}

class FruitTea extends Drink {
    public FruitTea(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void prepare() {
        System.out.println("Lắc với đá và trái cây tươi");
    }

    @Override
    public void displayInfo() {
        System.out.println("Loại: Trà trái cây");
        super.displayInfo();
        System.out.print("Cách pha chế: ");
        prepare();
    }
}

public class CoffeeShopPro {
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Drink> menu = new ArrayList<>();

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("========== COFFEESHOP PRO ==========");
            System.out.println("1. Thêm món vào Menu");
            System.out.println("2. Hiển thị Menu");
            System.out.println("3. Áp dụng mã giảm giá");
            System.out.println("4. Xóa món");
            System.out.println("5. Thống kê");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addDrink();
                    break;
                case 2:
                    showMenu();
                    break;
                case 3:
                    applyDiscountForAll();
                    break;
                case 4:
                    removeDrink();
                    break;
                case 5:
                    showStatistics();
                    break;
                case 6:
                    System.out.println("Kết thúc chương trình.");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }

            System.out.println();

        } while (choice != 6);
    }

    public static void addDrink() {
        System.out.println("1. Thêm Cà phê");
        System.out.println("2. Thêm Trà trái cây");
        System.out.print("Chọn loại đồ uống: ");
        int type = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nhập ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Nhập tên đồ uống: ");
        String name = scanner.nextLine();

        System.out.print("Nhập giá: ");
        double price = scanner.nextDouble();

        if (type == 1) {
            Drink coffee = new Coffee(id, name, price);
            menu.add(coffee);
            System.out.println("Đã thêm cà phê vào menu.");
        } else if (type == 2) {
            Drink fruitTea = new FruitTea(id, name, price);
            menu.add(fruitTea);
            System.out.println("Đã thêm trà trái cây vào menu.");
        } else {
            System.out.println("Loại đồ uống không hợp lệ.");
        }
    }

    public static void showMenu() {
        if (menu.isEmpty()) {
            System.out.println("Menu hiện chưa có món nào.");
            return;
        }

        System.out.println("========== MENU ĐỒ UỐNG ==========");

        for (Drink drink : menu) {
            drink.displayInfo();
            System.out.println("--------------------------------");
        }
    }

    public static void applyDiscountForAll() {
        if (menu.isEmpty()) {
            System.out.println("Menu hiện chưa có món nào để giảm giá.");
            return;
        }

        System.out.print("Nhập phần trăm giảm giá: ");
        double percentage = scanner.nextDouble();

        if (percentage <= 0 || percentage > 100) {
            System.out.println("Phần trăm giảm giá không hợp lệ.");
            return;
        }

        for (Drink drink : menu) {
            drink.applyDiscount(percentage);
        }

        System.out.println("Đã áp dụng giảm giá " + percentage + "% cho toàn bộ menu.");
    }

    public static void removeDrink() {
        if (menu.isEmpty()) {
            System.out.println("Menu hiện chưa có món nào để xóa.");
            return;
        }

        System.out.print("Nhập ID món cần xóa: ");
        int id = scanner.nextInt();

        Drink drink = findDrinkById(id);

        if (drink == null) {
            System.out.println("Không tìm thấy món có ID này.");
        } else {
            menu.remove(drink);
            System.out.println("Đã xóa món khỏi menu.");
        }
    }

    public static void showStatistics() {
        if (menu.isEmpty()) {
            System.out.println("Menu hiện chưa có dữ liệu để thống kê.");
            return;
        }

        double total = 0;

        for (Drink drink : menu) {
            total += drink.getPrice();
        }

        double average = total / menu.size();

        System.out.println("========== THỐNG KÊ ==========");
        System.out.println("Số lượng đồ uống trong menu: " + menu.size());
        System.out.printf("Tổng giá tiền các đồ uống: %.0f VND\n", total);
        System.out.printf("Giá trung bình: %.0f VND\n", average);
    }

    public static Drink findDrinkById(int id) {
        for (Drink drink : menu) {
            if (drink.getId() == id) {
                return drink;
            }
        }
        return null;
    }
}