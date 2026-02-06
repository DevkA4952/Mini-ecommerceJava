import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class CartService {
     CartDAO cartDAO;

    public CartService() {
        cartDAO = new CartDAO();
    }

    public String addItem(Cart cart) {
        Connection conn = null;
        try {
            conn = getConnection.getconnection();
            conn.setAutoCommit(false);
            if (cart.getQuantity() <= 0) {
                return "Cannot add item, the stock is less than 1";
            }

            boolean productAdded = cartDAO.addCartItems(cart, conn);
            if (productAdded) {
                conn.commit();
                return "Product added to cart Succesfully!!";
            } else {
                return "Error adding product";
            }
        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            return "System Error: " + e.getMessage();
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
//removing items from the cart
    public String removeItem(Cart cart) {
        Connection conn = null;
        try {
            conn = getConnection.getconnection();
            conn.setAutoCommit(false);


            boolean productRemoved= cartDAO.removeCartItem(cart, conn);
            if (productRemoved) {
                conn.commit();
                return "Product removed Succesfully!!";
            } else {
                return "Error adding product";
            }
        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            return "System Error: " + e.getMessage();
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

    //clearing evryitem after checkout

    public String clearCart(int userId) {
        Connection conn = null;
        try {
            conn = getConnection.getconnection(); // Ensure correct class name
            conn.setAutoCommit(false); // Start transaction

            // 1. Call the DAO method we found earlier
            boolean cartCleared = cartDAO.clearCartItems(userId, conn);

            if (cartCleared) {
                conn.commit(); // Save changes to the database
                return "All items removed from cart successfully!!";
            } else {
                conn.rollback();
                return "Cart was already empty or could not be cleared.";
            }
        } catch (Exception e) {
            try {
                if (conn != null) conn.rollback(); // Undo changes on error
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            return "System Error: " + e.getMessage();
        } finally {
            try {
                if (conn != null) conn.close(); // Always close the connection
            } catch (SQLException ex) {
                throw new RuntimeException("Error closing connection", ex);
            }
        }
    }

    //viewing items in a cart
    public List<CartItem> viewCart(int userId) {
        Connection conn = null;

        try {
            conn = getConnection.getconnection();

            return cartDAO.getCartItems(userId, conn);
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









