import java.sql.Connection;
import java.sql.SQLException;

public class UserService {
    UsersDAO usersDAO;

    public UserService() {
        usersDAO = new UsersDAO();
    }

    public String registerUser(Users users) {
        Connection conn = null;

        try {

            if ((users.getUsername() == null) || (users.getPassword() == null)) {
                return "Registraton failed!! username already exist";
            }

            conn = getConnection.getconnection();
            conn.setAutoCommit(false);

            boolean isRegistered = usersDAO.userRegister(users, conn);
            if (isRegistered) {
                conn.commit();
                return "User registration is successfull! Welcome" + users.getUsername();
            } else {
                conn.rollback();
                return "User registration failed!!!";
            }

        } catch (Exception e) {
            try {
                conn.rollback();
            } catch (SQLException ex) {
                throw new RuntimeException("Error during rollback", ex);
            }
            return "Error during registration: " + e.getMessage();
        } finally {
            try {
                if (conn != null)
                    conn.close();
                ;
            } catch (SQLException e) {
                throw new RuntimeException("Error closing connection", e);
            }
        }
    }

    public Users login(String username, String password) {
        Connection conn = null;
        try {
            conn = getConnection.getconnection();

            Users users = usersDAO.userLogin(username, password, conn);
            return users;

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

