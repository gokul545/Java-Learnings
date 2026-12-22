package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class JdbcDemo3 {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager
				.getConnection("jdbc:mysql://localhost:3306/javabuds","root","root");
		
		System.out.println("Database connected!!");
		
		
		String query = "INSERT INTO student_table VALUES (?, ?, ?, ?)";

        PreparedStatement pstmt = con.prepareStatement(query);
        
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter ID:");
        int id = scan.nextInt();
        
        pstmt.setInt(1, id);
        pstmt.setString(2, "Gokul");
        pstmt.setInt(3, 21);
        pstmt.setString(4, "IT");

        int value = pstmt.executeUpdate();

        if (value > 0) {
            System.out.println("Data inserted");
        } else {
            System.out.println("Insertion failed");
        }

        pstmt.close();
        con.close();
	}
}
