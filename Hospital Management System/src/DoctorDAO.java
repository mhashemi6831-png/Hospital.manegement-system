import java.sql.*;

public class DoctorDAO {
	
	public boolean addDoctor (Doctor doctor) {
		String sql="INSERT INTO Doctor (id,name,age,phoneNumber,address,medicalLicenseNumber,specialty)" + "VALUES(?,?,?,?,?,?,?)";
		
		try(Connection connection = DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql);) {
			
			statement.setString(1, doctor.getId());
			statement.setString(2, doctor.getName());
			statement.setInt(3, doctor.getAge());
			statement.setString(4, doctor.getPhoneNumber());
			statement.setString(5, doctor.getAddress());
			statement.setString(6, doctor.getMedicalLicenseNumber());
			statement.setString(7, doctor.getSpecialty());
			statement.executeUpdate();
			return true;
			
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

}
