import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

public class bdUtil {
    private String dbURL = "jdbc:mysql://localhost:3306/gestion_stock";
    private String dbUserName = "root";
    private String dbPwd = "admin";
    private static Connection
            connection = null;
    public bdUtil() {
    }

    public bdUtil(String dbURL, String dbUserName, String dbPwd) {
        this.dbURL = dbURL;
        this.dbUserName = dbUserName;
        this.dbPwd = dbPwd;
    }
    public Connection getConnection() {
        try {
            if (
                    connection == null ||
                            connection.isClosed()) {
                try {
                    System.
                            out.println("driver is charged automatically");
                    Connection connection =
                            DriverManager.
                                    getConnection(dbURL,dbUserName,dbPwd);
                    System.
                            out.println("Connection ok");
                    return connection;
                }
                catch (SQLException e) {
                    e.printStackTrace();
                }
            } else
                return
                        connection;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    public boolean testConnection() {
        try {
            if (
                    connection == null ||
                            connection.isClosed()) {
                try {
                    System.
                            out.println("driver is charged automatically");
                    Connection connection =
                            DriverManager.
                                    getConnection(dbURL,dbUserName,dbPwd);
                    System.
                            out.println("Connection ok");
                    connection.close();
                    return true;
                }
                catch (SQLException e) {
                    e.printStackTrace();
                }
            } else
                return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    public List<Article> getFromDB()
    {
        List<Article> articles = new ArrayList<>();
        try {
            bdUtil bd=new bdUtil( dbURL, dbUserName, dbPwd);
            Connection connection = bd.getConnection();
            String query = "SELECT * FROM Article";
            Statement stmt = connection.createStatement();
            ResultSet resultSet = stmt.executeQuery(query);
            Article art = null;
            while (resultSet.next()) {
                int c=(resultSet.getInt(1));
                double p=(resultSet.getDouble(2));
                String n=(resultSet.getString(3));
                int s= (resultSet.getInt(4));
                articles.add(new Article(c, n, p, s));
            }
            connection.close();
        }
        catch (SQLException exc) {
            exc.printStackTrace();
        }
        return articles;
    }
    public void setIntoDB( Article a) {
        try {
            bdUtil bd=new bdUtil( dbURL, dbUserName, dbPwd);
            Connection connection = bd.getConnection();
            int c= a.getCode();
            double p=a.getPrix();
            String n=a.getNom();
            int s= a.getQtit_stock();
            String query = "INSERT into Article Values (?,?,?,?)";
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setInt(1, c);
            stmt.setDouble(2, p);
            stmt.setString(3, n);
            stmt.setInt(4, s);
            int result = stmt.executeUpdate();
            System.
                    out.print(result);
            connection.close();
        }
        catch (SQLException exc) {exc.printStackTrace();}
    }

    public void deleteFromDB(int code) {
        try {
            Connection connection = getConnection();
            String query = "DELETE FROM Article WHERE code = ?";
            PreparedStatement stmt = connection.prepareStatement(query);
            stmt.setInt(1, code);
            stmt.executeUpdate();
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}