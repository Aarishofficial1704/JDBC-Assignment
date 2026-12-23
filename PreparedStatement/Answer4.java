package PreparedStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Answer4 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url = "jdbc:mysql://localhost:3306/studentdb3";
		String username = "root";
		String password = "1234";
				
		//Accept city and display students from that city.
		try(Connection con = DriverManager.getConnection(url, username, password);
				Scanner sc = new Scanner(System.in);){
			
			System.out.println("Enter the city:");
			String city = sc.nextLine();
		
	
			String sql = "SELECT * FROM Students WHERE city = ?";
			PreparedStatement ps  = con.prepareCall(sql);
			ps.setString(1,city);
			ResultSet rs = ps.executeQuery();
			 while(rs.next()) {
				 System.out.println("Id : " + rs.getInt("id"));
				 System.out.println("Name : " + rs.getString("name"));
				 System.out.println("Mark : " + rs.getInt("mark"));
				 System.out.println("City : " + rs.getString("city"));
				 
				 System.out.println("--------------------------");
			 }	
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
}