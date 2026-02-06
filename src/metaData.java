import java.sql.*;

public class metaData {
    public static void main(String[] args) {
        try {
            // 1. Establishing Connection
            Connection connection = getConnection.getconnection(); //
            DatabaseMetaData databaseMetaData = connection.getMetaData(); //

            // 2. Printing System Headers
            System.out.println("Database product name : " + databaseMetaData.getDatabaseProductName()); //
            System.out.println("Database product version : " + databaseMetaData.getDatabaseProductVersion()); //
            System.out.println("Database driver name : " + databaseMetaData.getDriverName()); //
            System.out.println("Database driver version : " + databaseMetaData.getDriverVersion()); //
            System.out.println("Database URL : " + databaseMetaData.getURL()); //
            System.out.println("Database current user : " + databaseMetaData.getUserName()); //
            System.out.println("============================================================== ");

            // 3. Getting List of Tables from your 'retail' schema
            // We use "retail" as the schema pattern to see your project tables only
            ResultSet result = databaseMetaData.getTables(null, "retail", "%", new String[] {"TABLE"}); //

            while (result.next()) {
                String tableName = result.getString("TABLE_NAME"); //
                System.out.println("\nTABLE: " + tableName);

                // 4. Getting List of Columns for this specific table
                ResultSet resultSet = databaseMetaData.getColumns(null, "retail", tableName, null); //

                // 5. Getting Primary Key information
                ResultSet primaryKeys = databaseMetaData.getPrimaryKeys(null, "retail", tableName); //

                // 6. Printing Columns (Name, Type, Size)
                while (resultSet.next()) {
                    String col_Name = resultSet.getString("COLUMN_NAME"); //
                    String col_Type = resultSet.getString("TYPE_NAME"); //
                    int col_Size = resultSet.getInt("COLUMN_SIZE"); //
                    System.out.println("\t" + col_Name + " - " + col_Type + "(" + col_Size + ")"); //
                }

                // 7. Printing Primary Keys
                while (primaryKeys.next()){
                    String primaryKeyColumn = primaryKeys.getString("COLUMN_NAME"); //
                    System.out.println("\t Primary Key Column: " + primaryKeyColumn); //
                }

                // Close local result sets to keep memory clean
                resultSet.close(); //
                primaryKeys.close(); //
            }

            // Clean up main result set and connection
            result.close(); //
            connection.close(); //

        } catch (Exception e) {
            System.out.println("Status: Not connected or error occurred."); //
            e.printStackTrace();
        }
    }
}