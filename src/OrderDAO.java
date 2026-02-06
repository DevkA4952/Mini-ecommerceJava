import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.sql.Date;

public class OrderDAO {
    public boolean insertOrder(Order order, Connection connection){
        final String insertOrderQuery = "INSERT into retail.orders (user_id, pid, order_date, quantity, total_price) VALUES (?,?,?,?,?)";
        try{
            PreparedStatement ps= connection.prepareStatement(insertOrderQuery);

            ps.setInt(1,order.getUserId());
            ps.setInt(2,order.getPid());
            ps.setDate(3, new java.sql.Date(order.getOrderDate().getTime()));
            ps.setInt(4,order.getQuantity());
            ps.setBigDecimal(5,order.getTotalPrice());

            int updateOrder= ps.executeUpdate();

            return  updateOrder>0;


        } catch (Exception e) {
            e.printStackTrace();
            return  false;

        }
    }

    public List<Order> getUserOrderHistory(int userId, Connection connection){
        final String orderHistoryQuery = " SELECT * FROM retail.orders WHERE user_id=?";
        List<Order> orderList=new ArrayList<>();
        try{
            PreparedStatement ps= connection.prepareStatement(orderHistoryQuery);
            ps.setInt(1,userId);

            ResultSet rs= ps.executeQuery();
            while(rs.next()){
                Order order=new Order();

                order.setOid(rs.getInt(1));
                order.setUserId(rs.getInt(2));
                order.setPid(rs.getInt(3));
                order.setOrderDate(rs.getDate(4));
                order.setQuantity(rs.getInt(5));
                order.setTotalPrice(rs.getBigDecimal(6));

                orderList.add(order);
            }
            return  orderList;

        } catch (Exception e) {
            e.printStackTrace();

    }
        return null;
    }

}
