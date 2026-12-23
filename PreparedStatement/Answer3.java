package PreparedStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Answer3 {
		public static void main(String[] args) {
			// TODO Auto-generated method stub
			String url = "jdbc:mysql://localhost:3306/studentdb3";
			String username = "root";
			String password = "1234";
					
			//Accept student ID and display student details.
			try(Connection con = DriverManager.getConnection(url, username, password);
					Scanner sc = new Scanner(System.in);){
				
				System.out.println("Enter the id :");
				int id = sc.nextInt();
				sc.nextLine();
				
				String sql = "SELECT * FROM Students WHERE id = ?";
				PreparedStatement ps  = con.prepareCall(sql);
			
				ps.setInt(1,id);
				ResultSet rs = ps.executeQuery();
				 if(rs.next()) {
					 System.out.println("Id : " + rs.getInt("id"));
					 System.out.println("Name : " + rs.getString("name"));
					 System.out.println("Mark : " + rs.getInt("mark"));
					 System.out.println("City : " + rs.getString("city"));
				 }else {
				System.out.println("Student not found");
				 }
			}catch(SQLException e) {
				e.printStackTrace();
			}
		}
	}