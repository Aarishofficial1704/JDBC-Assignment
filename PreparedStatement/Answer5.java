package PreparedStatement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class Answer5 {
		public static void main(String[] args) {
			// TODO Auto-generated method stub
			String url = "jdbc:mysql://localhost:3306/studentdb3";
			String username = "root";
			String password = "1234";
					
			//Accept student ID and delete the record.
			try(Connection con = DriverManager.getConnection(url, username, password);
					Scanner sc = new Scanner(System.in);){
				
				System.out.println("Enter the id:");
				int id = sc.nextInt();
				sc.nextLine();
			
				String sql = "DELETE FROM Students WHERE id = ?";	
				CallableStatement ps  = con.prepareCall(sql);
				ps.setInt(1,id);

				int rows = ps.executeUpdate();				
				System.out.println(rows + " rows deleted");
			}catch(SQLException e) {
				e.printStackTrace();
			}
		}
	}