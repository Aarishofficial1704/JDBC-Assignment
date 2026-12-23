package CallableStatement;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Types;

public class Question5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url = "jdbc:mysql://localhost:3306/studentdb3";
		String username = "root";
		String password = "1234";
		
		try (
			Connection con = DriverManager.getConnection(url,username,password)
		){
			CallableStatement cs =
				    con.prepareCall("{CALL sp_DisplayMark(?,?)}");
				cs.setInt(1, 1);
				cs.registerOutParameter(2, Types.INTEGER);
				cs.execute();
				int mark = cs.getInt(2);
				System.out.println("Student Mark: " + mark);
            // Step 5: Close resources
            cs.close();
            con.close();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}

	}

}