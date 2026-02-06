import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class ProductService {
    ProductDAO productDAO;

    public ProductService() {
        productDAO = new ProductDAO();
    }

    public List<Product> allProductList() {
        Connection conn = null;

        try {
            conn = getConnection.getconnection();
            // Calling the DAO to fetch the full catalog
            return productDAO.getAllProducts(conn);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            // 4. CRITICAL: Close the connection no matter what happens
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException ex) {
                throw new RuntimeException("Error closing connection", ex);
            }
        }
    }

    public Product searchProduct(int pid) {
        Connection conn = null;

        try {
            conn = getConnection.getconnection();
            // Matching the method name we wrote in your ProductDAO
            return productDAO.getProductId(pid, conn);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            // 4. CRITICAL: Close the connection no matter what happens
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException ex) {
                throw new RuntimeException("Error closing connection", ex);
            }
        }
    }
}
