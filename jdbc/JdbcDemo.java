package jdbc;
		

		import java.sql.Connection;
		import java.sql.DriverManager;
		import java.sql.ResultSet;
		import java.sql.SQLException;
		import java.sql.Statement;

		public class JdbcDemo {
			public static void main(String[] args) throws ClassNotFoundException, SQLException {
				Class.forName("com.mysql.cj.jdbc.Driver");
				Connection con = DriverManager
						.getConnection("jdbc:mysql://localhost:3306/javabuds","root","root");
				System.out.println("Database connected!!");
				
				Statement stmt = con.createStatement();
				
				ResultSet rs =  stmt.executeQuery("select * from student_table");
				
//				System.out.println(rs);
				
				while (rs.next()) {
		            System.out.println(rs.getInt(1) + " " +
		                               rs.getString(2)+ " " +
		                               rs.getInt(3)+" "+rs.getString(4));
		        }
			}
		}
		
		
		
	

