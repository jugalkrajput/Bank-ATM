import java.sql.*;
public class DbConnection 
{
	public static Connection getConnection()throws Exception
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc4", "root", "mysql");
		return con;
	}
}
