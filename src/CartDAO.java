import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CartDAO {
public boolean addCartItems(Cart cart, Connection connection){
    final String addCartItemsQuery= "INSERT INTO retail.cart (user_id, pid, quantity)"  +
            " VALUES (?, ?, ?)" + "ON DUPLICATE KEY UPDATE quantity = quantity + VALUES(quantity)";

    try {
            {
                PreparedStatement ps= connection.prepareStatement(addCartItemsQuery);
                ps.setInt(1, cart.getUserId());
                ps.setInt(2,cart.getPid());
                ps.setInt(3,cart.getQuantity());

                int rowsAffected= ps.executeUpdate();
                return rowsAffected>0;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<CartItem> getCartItems(int userId, Connection connection){
            List<CartItem> cartItems=new ArrayList<>();

            final String getItemsCartQuery= "SELECT p.pid,c.cart_id, p.pname, p.price, c.quantity,(p.price* c.quantity) as total " +"FROM retail.cart c " + "JOIN retail.products p ON c.pid = p.pid " +"WHERE c.user_id =?";
            try{
                PreparedStatement ps= connection.prepareStatement(getItemsCartQuery);
                ps.setInt(1,userId);
                ResultSet rs= ps.executeQuery();
                while(rs.next()){
                    CartItem item= new CartItem();
                    // Using Column Names is safer than Index numbers!

                    // FIX: Set PID so OrderService knows WHAT to buy
                    item.setPid(rs.getInt("pid"));
                    // FIX: Set CartID so you can track the specific cart row
                    item.setCartId(rs.getInt("cart_id"));
                    item.setPname(rs.getString("pname"));
                    item.setPrice(rs.getBigDecimal("price"));
                    item.setQuantity(rs.getInt("quantity"));
                    item.setTotal(rs.getBigDecimal("total"));

                    cartItems.add(item);

                }
                return cartItems;

            }catch (Exception e){
                e.printStackTrace();
                return null;
            }

        }

        public boolean removeCartItem(Cart cart, Connection connection){
            final  String deleteItemCartQuery = "DELETE FROM retail.cart WHERE user_id =? AND pid=?";
            try{
                PreparedStatement ps= connection.prepareStatement(deleteItemCartQuery);

                ps.setInt(1,cart.getUserId());
                ps.setInt(2, cart.getPid());

                int rowsAfft= ps.executeUpdate();
                return rowsAfft>0;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }

 //clearing the cart
    public boolean clearCartItems(int userId, Connection connection){
        final  String clearCartQuery = "DELETE FROM retail.cart WHERE user_id =?";
        try{
            PreparedStatement ps= connection.prepareStatement(clearCartQuery);

            ps.setInt(1,userId);

            int rowsAffct= ps.executeUpdate();
            return rowsAffct>0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }



}
