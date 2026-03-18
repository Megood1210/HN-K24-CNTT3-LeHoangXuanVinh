import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

abstract class Product {
    protected String id;
    protected String name;
    protected double price;

    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public abstract void displayInfo();
}

class PhysicalProduct extends Product {
    private double weight;

    public PhysicalProduct(String id, String name, double price, double weight) {
        super(id, name, price);
        this.weight = weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public void displayInfo() {
        System.out.println("Physical Product | ID: " + id + " | Name: " + name + " | Price: " + price + " | Weight: " + weight + " kg");
    }
}

class DigitalProduct extends Product {
    private double size;

    public DigitalProduct(String id, String name, double price, double size) {
        super(id, name, price);
        this.size = size;
    }

    public void setSize(double size) {
        this.size = size;
    }

    @Override
    public void displayInfo() {
        System.out.println("Digital Product | ID: " + id + " | Name: " + name + " | Price: " + price + " | Size: " + size + " MB");
    }
}

class ProductFactory {
    public static Product createProduct(int type, String id, String name, double price, double extra) {
        if (type == 1) {
            return new PhysicalProduct(id, name, price, extra);
        } else if (type == 2) {
            return new DigitalProduct(id, name, price, extra);
        }
        return null;
    }
}

class ProductDatabase {
    private static ProductDatabase instance;
    private List<Product> products;

    private ProductDatabase() {
        products = new ArrayList<>();
    }

    public static ProductDatabase getInstance() {
        if (instance == null) {
            instance = new ProductDatabase();
        }
        return instance;
    }

    public void addProduct(Product p) {
        products.add(p);
    }

    public List<Product> getProducts() {
        return products;
    }

    public Product findById(String id) {
        for (Product p : products) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    public void deleteProduct(String id) {
        Product p = findById(id);
        if (p != null) {
            products.remove(p);
            System.out.println("Đã xoá sản phẩm.");
        }else{
            System.out.println("Không tìm thấy sản phẩm.");
        }
    }
}

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductDatabase db = ProductDatabase.getInstance();

        while (true) {
            System.out.println("---------------------- QUẢN LÝ SẢN PHẨM ----------------------");
            System.out.println("1. Thêm mới sản phẩm");
            System.out.println("2. Xem danh sách sản phẩm");
            System.out.println("3. Cập nhật thông tin sản phẩm");
            System.out.println("4. Xoá sản phẩm");
            System.out.println("5. Thoát");
            System.out.println("----------------------------------------------------------------");
            System.out.print("Lựa chọn của bạn: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("1. Physical Product");
                    System.out.println("2. Digital Product");
                    System.out.print("Chọn loại: ");
                    int type = sc.nextInt();
                    sc.nextLine();

                    System.out.print("ID: ");
                    String id = sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    if (type == 1) {
                        System.out.print("Weight: ");
                        double weight = sc.nextDouble();

                        Product p = ProductFactory.createProduct(type, id, name, price, weight);
                        db.addProduct(p);

                    } else if (type == 2) {
                        System.out.print("Size (MB): ");
                        double size = sc.nextDouble();

                        Product p = ProductFactory.createProduct(type, id, name, price, size);
                        db.addProduct(p);
                    }

                    System.out.println("Thêm sản phẩm thành công");
                    break;
                case 2:
                    List<Product> list = db.getProducts();

                    if (list.isEmpty()) {
                        System.out.println("Danh sách trống.");
                    } else {
                        for (Product p : list) {
                            p.displayInfo();
                        }
                    }
                    break;
                case 3:
                    System.out.print("Nhập ID cần cập nhật: ");
                    String updateId = sc.nextLine();

                    Product p = db.findById(updateId);

                    if (p == null) {
                        System.out.println("Không tìm thấy sản phẩm.");
                    } else {
                        System.out.print("Tên mới: ");
                        String newName = sc.nextLine();

                        System.out.print("Giá mới: ");
                        double newPrice = sc.nextDouble();

                        p.setName(newName);
                        p.setPrice(newPrice);

                        if (p instanceof PhysicalProduct) {
                            System.out.print("Weight mới: ");
                            double w = sc.nextDouble();
                            ((PhysicalProduct) p).setWeight(w);
                        }

                        if (p instanceof DigitalProduct) {
                            System.out.print("Size mới: ");
                            double s = sc.nextDouble();
                            ((DigitalProduct) p).setSize(s);
                        }

                        System.out.println("Cập nhật thành công");
                    }
                    break;
                case 4:
                    System.out.print("Nhập ID cần xoá: ");
                    String deleteId = sc.nextLine();

                    db.deleteProduct(deleteId);
                    break;
                case 5:
                    System.out.println("Thoát chương trình.");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }
        }
    }
}