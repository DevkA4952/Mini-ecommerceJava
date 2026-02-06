import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsersDAO {
    public boolean userRegister(Users user, Connection connection){
        try{
            final String userRegisterQuery = "INSERT INTO retail.users(username, password,email, address) VALUES (?,?,?,?)";

            PreparedStatement ps= connection.prepareStatement(userRegisterQuery);

            ps.setString(1,user.getUsername());
            ps.setString(2,user.getPassword());
            ps.setString(3, user.getEmail());
            ps.setString(4,user.getAddress());

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public Users userLogin(String username, String password, Connection connection){
        final String loginQuery= "SELECT * from retail.users WHERE username=? AND password=?";
        Users u = null;
        try{
            PreparedStatement ps= connection.prepareStatement(loginQuery);

            ps.setString(1,username);
            ps.setString(2,password);

            ResultSet rs= ps.executeQuery();
            if(rs.next()){
                u=new Users();
                u.setUserId(rs.getInt(1));
                u.setUsername(rs.getString(2));
                u.setPassword(rs.getString(3));
                u.setEmail(rs.getString(4));
                u.setAddress(rs.getString(5));
            }
            return u;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }


}
