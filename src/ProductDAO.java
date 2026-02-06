import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {
    public List<Product> getAllProducts(Connection connection){
        final String getProductsQuery= " SELECT * from retail.products";
        List<Product> productList=new ArrayList<>();
        try{
            PreparedStatement ps= connection.prepareStatement(getProductsQuery);
            ResultSet rs= ps.executeQuery();

            while(rs.next()){
                Product p=new Product();

                p.setPid(rs.getInt(1));
                p.setPname(rs.getString(2));
                p.setPrice(rs.getBigDecimal(3));
                p.setStock(rs.getInt(4));

                productList.add(p);
            }
            return productList;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean UpdateStock(int pid, int DesiredStock,Connection connection){
        final String updatestockQuery = "UPDATE retail.products SET stock= stock-? WHERE pid=? AND stock>= ?";
        try{
            PreparedStatement ps= connection.prepareStatement(updatestockQuery);
            ps.setInt(1,DesiredStock);
            ps.setInt(2,pid);
            ps.setInt(3,DesiredStock);

            int updateRows= ps.executeUpdate();
            return updateRows>0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;

        }

    }

    public Product getProductId(int pid,Connection connection){
        final String productIdQuery= "SELECT * from retail.products WHERE pid=?";

        try{
            PreparedStatement ps= connection.prepareStatement(productIdQuery);

            ps.setInt(1,pid);
            ResultSet rs= ps.executeQuery();

            if(rs.next()){
                Product p=new Product();
                p.setPid(rs.getInt(1));
                p.setPname(rs.getString(2));
                p.setPrice(rs.getBigDecimal(3));
                p.setStock(rs.getInt(4));
                return p;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }


}
