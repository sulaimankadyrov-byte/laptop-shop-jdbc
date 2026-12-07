import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class LaptopRepository {

    public void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS LAPTOP ("
                + "id INT PRIMARY KEY, "
                + "name VARCHAR(50) NOT NULL, "
                + "category VARCHAR(20) NOT NULL, "
                + "price DOUBLE NOT NULL, "
                + "quantity INT NOT NULL, "
                + "gpu VARCHAR(30), "
                + "refresh_rate INT, "
                + "battery_hours INT, "
                + "has_numpad BOOLEAN, "
                + "weight_kg DOUBLE, "
                + "screen_size DOUBLE)";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Create table error: " + e.getMessage());
        }
    }

    public boolean save(Product product) {
        String sql;
        if (product instanceof GamingLaptop) {
            sql = "INSERT INTO LAPTOP (id, name, category, price, quantity, gpu, refresh_rate) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        } else if (product instanceof OfficeLaptop) {
            sql = "INSERT INTO LAPTOP (id, name, category, price, quantity, battery_hours, has_numpad) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        } else {
            sql = "INSERT INTO LAPTOP (id, name, category, price, quantity, weight_kg, screen_size) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        }

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, product.getId());
            pstmt.setString(2, product.getName());
            pstmt.setString(3, product.getCategory());
            pstmt.setDouble(4, product.getPrice());
            pstmt.setInt(5, product.getQuantity());

            if (product instanceof GamingLaptop) {
                GamingLaptop gaming = (GamingLaptop) product;
                pstmt.setString(6, gaming.getGpu());
                pstmt.setInt(7, gaming.getRefreshRate());
            } else if (product instanceof OfficeLaptop) {
                OfficeLaptop office = (OfficeLaptop) product;
                pstmt.setInt(6, office.getBatteryHours());
                pstmt.setBoolean(7, office.isHasNumpad());
            } else {
                Ultrabook ultrabook = (Ultrabook) product;
                pstmt.setDouble(6, ultrabook.getWeightKg());
                pstmt.setDouble(7, ultrabook.getScreenSize());
            }

            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Insert error! A laptop with ID=" + product.getId() + " may already exist.");
            return false;
        }
    }

    public List<Product> findAll() {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM LAPTOP ORDER BY id";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(createProduct(rs));
            }
        } catch (SQLException e) {
            System.out.println("Read error: " + e.getMessage());
        }
        return list;
    }

    public Product findById(int id) {
        String sql = "SELECT * FROM LAPTOP WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return createProduct(rs);
            }
        } catch (SQLException e) {
            System.out.println("Read error: " + e.getMessage());
        }
        return null;
    }

    public List<Product> findByCategory(String category) {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM LAPTOP WHERE category = ? ORDER BY id";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, category);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(createProduct(rs));
            }
        } catch (SQLException e) {
            System.out.println("Read error: " + e.getMessage());
        }
        return list;
    }

    public List<Product> findByMaxPrice(double maxPrice) {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM LAPTOP WHERE price <= ? ORDER BY price";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, maxPrice);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(createProduct(rs));
            }
        } catch (SQLException e) {
            System.out.println("Read error: " + e.getMessage());
        }
        return list;
    }

    public int updatePrice(int id, double newPrice) {
        if (newPrice < 0) {
            System.out.println("Invalid price");
            return 0;
        }
        String sql = "UPDATE LAPTOP SET price = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, newPrice);
            pstmt.setInt(2, id);
            return pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Update error: " + e.getMessage());
            return 0;
        }
    }

    public int delete(int id) {
        String sql = "DELETE FROM LAPTOP WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Delete error: " + e.getMessage());
            return 0;
        }
    }

    public void deleteAll() {
        String sql = "DELETE FROM LAPTOP";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
        } catch (SQLException e) {
            System.out.println("Delete error: " + e.getMessage());
        }
    }

    public int count() {
        String sql = "SELECT COUNT(*) FROM LAPTOP";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println("Read error: " + e.getMessage());
        }
        return 0;
    }

    public double getTotalStockValue() {
        String sql = "SELECT SUM(price * quantity) FROM LAPTOP";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (SQLException e) {
            System.out.println("Read error: " + e.getMessage());
        }
        return 0;
    }

    private Product createProduct(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String name = rs.getString("name");
        String category = rs.getString("category");
        double price = rs.getDouble("price");
        int quantity = rs.getInt("quantity");

        if (category.equals("Gaming laptop")) {
            return new GamingLaptop(id, name, price, quantity,
                    rs.getString("gpu"), rs.getInt("refresh_rate"));
        }
        if (category.equals("Office laptop")) {
            return new OfficeLaptop(id, name, price, quantity,
                    rs.getInt("battery_hours"), rs.getBoolean("has_numpad"));
        }
        return new Ultrabook(id, name, price, quantity,
                rs.getDouble("weight_kg"), rs.getDouble("screen_size"));
    }
}
