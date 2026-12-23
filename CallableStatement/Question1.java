package CallableStatement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Question1 {
	public static void main(String[] args) {
		
		String url = "jdbc:mysql://localhost:3306/studentdb3";
		String username = "root";
		String password = "1234";
		
		try (
			Connection con = DriverManager.getConnection(url,username,password)
		){
			
			 // Step 2: CallableStatement
            CallableStatement cs =
                con.prepareCall("{CALL sp_InsertStudent(?,?,?,?)}");

            // Step 3: Pass parameters
            cs.setInt(1, 7);
            cs.setString(2, "Mugilan");
            cs.setInt(3, 95);
            cs.setString(4, "Kerala");

            // Step 4: Execute procedure
            cs.execute();

            System.out.println("Student inserted successfully!");

            // Step 5: Close resources
            cs.close();
            con.close();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}

	}
}
