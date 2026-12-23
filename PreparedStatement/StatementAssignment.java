package PreparedStatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StatementAssignment {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String URL = "jdbc:mysql://localhost:3306/studentdb3";
		 String username = "root";
		 String password = "1234";
		 
		 try {
			 Connection con = DriverManager.getConnection(URL, username, password);
			 Statement st = con.createStatement();
			 
			//Insert a new student record.
			 st.executeUpdate("INSERT INTO Students VALUES(3,'Arun',9,'kallal'),(4,'Aadhi',89,'Chennai')");
			 System.out.println("Data Inserted Successfully");
			 
			//Display all student records.
			 ResultSet rs =  st.executeQuery("SELECT * FROM Students");
			 
				 while(rs.next()) {
					 System.out.println("Id : " + rs.getInt("id"));
					 System.out.println("Name : " + rs.getString("name"));
					 System.out.println("Mark : " + rs.getInt("mark"));
					 System.out.println("City : " + rs.getString("city"));
					 System.out.println("------------------------");
				 }
			 
			//Update Arun's mark to 95.
			 st.executeUpdate("UPDATE Students SET mark = 95 WHERE name = 'ARUN'");
			 System.out.println("Data Updated Successfully");
			 
			//Delete student with ID 3.
			 st.executeUpdate("DELETE FROM Students WHERE id = 3");
			 System.out.println("Row Deleted Successfully");
			 
			//Display students who scored above 80.
			 ResultSet rs1 = st.executeQuery("SELECT * FROM Students WHERE mark > 80");
			 while(rs1.next()) {
				 System.out.println("Id : " + rs1.getInt("id"));
				 System.out.println("Name : " + rs1.getString("name"));
				 System.out.println("Mark : " + rs1.getInt("mark"));
				 System.out.println("City : " + rs1.getString("city"));	 
				 System.out.println("------------------------");
			 }
			 con.close();
		 }catch(SQLException e) {
			 e.printStackTrace();
		 }	
	}
}
