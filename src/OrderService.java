import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;

public class OrderService {
    ProductDAO productDAO;
    OrderDAO orderDAO;
    UsersDAO usersDAO;
    CartDAO cartDAO;

    public OrderService(){
        productDAO = new ProductDAO();
        orderDAO =new OrderDAO();
        usersDAO=new UsersDAO();
        cartDAO= new CartDAO();
    }

    public String  processOrder(int userId,int pid, int quantity){
        Connection connection=null;
        BigDecimal total= BigDecimal.ZERO;

        try{
            connection= getConnection.getconnection();
            connection.setAutoCommit(false);
            //check if the product user gave is in the product table
            Product product = productDAO.getProductId(pid, connection);

            if (product == null) {
                return "Product not found";
            }//if no product found
            if(product.getStock()< quantity) return "Insufficient stock"; // if product is out of stock

            //updating the stock
            boolean updatedStock= productDAO.UpdateStock(pid,quantity,connection);
            // 4. Remove from Cart (The Missing Link!) 🛒🗑️
            // Even if the user didn't use the cart, we try to clear this item for them.
            Cart cart=new Cart();
            cartDAO.removeCartItem(cart, connection);

            //calculating total price and processing the order
            total = product.getPrice().multiply(new BigDecimal(quantity));//calculating total price
            Order order=new Order();//creating order object

            order.setUserId(userId);
            order.setPid(pid);
            order.setQuantity(quantity);
            order.setTotalPrice(total);
            order.setOrderDate(new java.sql.Date(System.currentTimeMillis()));

            //insert order to order table
            boolean orderInserted= orderDAO.insertOrder(order,connection);

            //check if order is placed and stock is updated, then only we will commit
            if(updatedStock && orderInserted){
                connection.commit();
                return "Order is placed of rupess:" +total;
            }
            else{
                try{
                    if (connection != null) connection.rollback();;
                    return "order processing failed!!";
                } catch (SQLException ex) {
                    throw new RuntimeException(ex);
                }
            }

        } catch (Exception e) {
            try{
                if (connection != null)
                    connection.rollback();
                return "Error during processing: " + e.getMessage();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
            //e.printStackTrace();
        }finally {
            try{
            if(connection!= null)
                connection.close();;
            } catch (SQLException e) {
                    throw new RuntimeException(e);
            }
        }
    }

    public List<Order> getUserOrderHistory(int userId) {
        Connection connection = null;
        try {
            // 1. Get connection from your utility class
            connection = getConnection.getconnection();

            // 2. Call the DAO to fetch records for this specific user
            // This assumes your OrderDAO has a method called 'getUserOrders'
            return orderDAO.getUserOrderHistory(userId, connection);

        } catch (Exception e) {
            System.out.println("Error fetching order history: " + e.getMessage());
            return null;
        } finally {
            // 3. Always close your connection to prevent memory leaks
            try {
                if (connection != null) connection.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

}
