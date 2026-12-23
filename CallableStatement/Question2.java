package CallableStatement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Question2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url = "jdbc:mysql://localhost:3306/studentdb3";
		String username = "root";
		String password = "1234";
		
		try (
			Connection con = DriverManager.getConnection(url,username,password)
		){
			
			 // Step 2: CallableStatement
            CallableStatement cs =
                con.prepareCall("{CALL sp_UpdateMark(?,?)}");

            // Step 3: Pass parameters
            cs.setInt(1, 6);
            cs.setInt(2 ,300);
         
            // Step 4: Execute procedure
            cs.executeUpdate();

            System.out.println("Mark updated successfully!");

            // Step 5: Close resources
            cs.close();
            con.close();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}

	}

}
