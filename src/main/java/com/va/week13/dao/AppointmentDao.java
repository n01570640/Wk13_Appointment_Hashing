package com.va.week13.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.va.week13.model.Appointment;

//DAO for the appointment table. Handles inserting appointment records
public class AppointmentDao {

	//method for inserting values to db using Prepared statements
	public int registerAppointment(Appointment appt) throws ClassNotFoundException {
		
		//sql statement with placeholder
		String INSERT_APPT_SQL = "INSERT INTO appointment"
				+ "(pname, phone, email, symptoms, appt_date, department, gender, appt_time)"
				+ "VALUES (?,?,?,?,?,?,?,?)";
		
		int result = 0;
		
		//load the MySql driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		try (Connection connection = DriverManager.getConnection("jdbc:mysql://192.168.2.123:3306/cpan368?useSSL=false&allowPublicKeyRetrieval=true", "cpan368_gurpreetKaur",
                "cssemester6")) {
			
			PreparedStatement ps = connection.prepareStatement(INSERT_APPT_SQL);
			
			//set each parameter, order must match the column order of SQL statement above
			ps.setString(1, appt.getPname());
			ps.setString(2, appt.getPhone());
			ps.setString(3, appt.getEmail());
			ps.setString(4, appt.getSymptoms());
			ps.setString(5,  appt.getApptDate());
			ps.setString(6, appt.getDepartment());
			ps.setString(7, appt.getGender());
			ps.setString(8, appt.getApptTime());
			
			result = ps.executeUpdate();
			
		} catch (SQLException e){
			printSQLException(e);			
		}
		
		return result;
	}
	
	//helper to print detailed SQL error infor
	private void printSQLException(SQLException ex) {
		for (Throwable e : ex) {
			if (e instanceof SQLException) {
				e.printStackTrace(System.err);
				System.err.println("SQLState: " + ((SQLException) e).getSQLState());
				System.err.println("Error Code: " + ((SQLException) e).getErrorCode());
				System.err.println("Message: " + e.getMessage());
				Throwable t = ex.getCause();
				while (t != null) {
					System.out.println("Cause: " + t);
					t = t.getCause();
				}
			}
		}
	}
}
