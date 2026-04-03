package hotel.managment.system;
import java.sql.*;

public class Conn {

    private Connection c;
     public Connection getConnection(){
         return c;
     }

    public Conn(){
        try {
            System.out.println("Loading JDBC Driver...");
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotelmanagnentsystem","root","Turi.cr7");

            System.out.println("connecting to MySQL..." + c);

        }
        catch(Exception e){
            System.out.println("Failed to Connect to database");
            e.printStackTrace();
        }
    }
}
