package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcDemo2 {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager
				.getConnection("jdbc:mysql://localhost:3306/javabuds","root","root");
		
		System.out.println("Database connected!!");
		
		
		Statement stmt = con.createStatement();
		
		int value = stmt.executeUpdate("insert into student_table values (104,'Pavithra',17,'CSE')");
		
		if(value>0) {
			System.out.println("Data inserted");
		}else {
			System.out.println("Insertion failed");
		}
		
	}
}
