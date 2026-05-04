import java.sql.*;
import java.util.*;

// ================= DB Connection =================
class DBConnection {
    static final String URL = "jdbc:mysql://localhost:3306/supermarket";
    static final String USER = "root";
    static final String PASS = "1234";

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}

// ================= Product Model =================
class Product {
    private int id;
    private String name;
    private double price;
    private int quantity;

    public Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // getter
    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
}

// ================= Bill Item =================
class BillItem {
    private Product product;
    private int quantity;
    private double total;

    public BillItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
        this.total = product.getPrice() * quantity;
    }

    public double getTotal() { return total; }
    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
}

// ================= Bill =================
class Bill {
    private List<BillItem> items = new ArrayList<>();
    private double total;
    private double tax;
    private double finalAmount;

    // item add করা
    public void addItem(BillItem item) {
        items.add(item);
    }

    // total + tax calculate
    public void calculate() {
        total = 0;
        for (BillItem item : items) {
            total += item.getTotal();
        }
        tax = total * 0.10;
        finalAmount = total + tax;
    }

    public double getTotal() { return total; }
    public double getTax() { return tax; }
    public double getFinalAmount() { return finalAmount; }
    public List<BillItem> getItems() { return items; }
}

// ================= Product DAO =================
class ProductDAO {

    // product add
    public void addProduct(Product p) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO products(name,price,quantity) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getName());
            ps.setDouble(2, p.getPrice());
            ps.setInt(3, p.getQuantity());

            ps.executeUpdate();
            con.close();

            System.out.println("✅ Product Added");

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    // সব product দেখানো
    public List<Product> getAllProducts() {
        List<Product> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM products");

            while (rs.next()) {
                list.add(new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("quantity")
                ));
            }

            con.close();

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }

        return list;
    }

    // id দিয়ে product খোঁজা
    public Product getProductById(int id) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM products WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Product p = new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        rs.getInt("quantity")
                );
                con.close();
                return p;
            }

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }

        return null;
    }
}

// ================= Bill DAO =================
class BillDAO {

    // bill save করা
    public int saveBill(Bill bill) {
        int billId = 0;

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO bills(total,tax,final_amount) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            ps.setDouble(1, bill.getTotal());
            ps.setDouble(2, bill.getTax());
            ps.setDouble(3, bill.getFinalAmount());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                billId = rs.getInt(1);
            }

            con.close();

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }

        return billId;
    }

    // bill items save করা
    public void saveBillItems(int billId, List<BillItem> items) {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO bill_items(bill_id,product_id,quantity,total) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            for (BillItem item : items) {
                ps.setInt(1, billId);
                ps.setInt(2, item.getProduct().getId());
                ps.setInt(3, item.getQuantity());
                ps.setDouble(4, item.getTotal());
                ps.executeUpdate();
            }

            con.close();

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}

// ================= Main Class =================
public class Main {

    static Scanner sc = new Scanner(System.in);
    static ProductDAO productDAO = new ProductDAO();
    static BillDAO billDAO = new BillDAO();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== Supermarket System =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Create Bill");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: addProduct(); break;
                case 2: viewProducts(); break;
                case 3: createBill(); break;
                case 4: return;
            }
        }
    }

    // product add
    static void addProduct() {
        System.out.print("Name: ");
        String name = sc.next();

        System.out.print("Price: ");
        double price = sc.nextDouble();

        System.out.print("Quantity: ");
        int qty = sc.nextInt();

        productDAO.addProduct(new Product(0, name, price, qty));
    }

    // product show
    static void viewProducts() {
        List<Product> list = productDAO.getAllProducts();

        for (Product p : list) {
            System.out.println(p.getId() + " " + p.getName() + " " + p.getPrice());
        }
    }

    // bill তৈরি
    static void createBill() {

        Bill bill = new Bill();

        while (true) {
            System.out.print("Product ID (0 to stop): ");
            int id = sc.nextInt();

            if (id == 0) break;

            Product p = productDAO.getProductById(id);

            if (p == null) {
                System.out.println("❌ Product not found");
                continue;
            }

            System.out.print("Quantity: ");
            int qty = sc.nextInt();

            bill.addItem(new BillItem(p, qty));
        }

        // calculation
        bill.calculate();

        // show bill
        System.out.println("Total: " + bill.getTotal());
        System.out.println("Tax: " + bill.getTax());
        System.out.println("Final: " + bill.getFinalAmount());

        // DB save
        int billId = billDAO.saveBill(bill);
        billDAO.saveBillItems(billId, bill.getItems());

        System.out.println("✅ Bill Saved!");
    }
}