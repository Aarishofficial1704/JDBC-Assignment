package CallableStatement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Question4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url = "jdbc:mysql://localhost:3306/studentdb3";
		String username = "root";
		String password = "1234";
		
		try (
			Connection con = DriverManager.getConnection(url,username,password)
		){
			
			CallableStatement cs =
				    con.prepareCall("{CALL sp_DisplayStudent(?)}");
				cs.setInt(1, 2);
				ResultSet rs = cs.executeQuery();
				while (rs.next()) {

				    System.out.println("ID: " + rs.getInt("id"));
				    System.out.println("Name: " + rs.getString("name"));
				    System.out.println("Mark: " + rs.getInt("mark"));
				    System.out.println("City: " + rs.getString("city"));
				}
            // Step 5: Close resources
            cs.close();
            con.close();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}

	}

}
