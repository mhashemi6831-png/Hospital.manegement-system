import java.sql.*;
import java.util.ArrayList;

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
	public boolean updateDoctor(Doctor doctor) {
	    String sql = "UPDATE Doctor SET name=?, age=?, phoneNumber=?, address=?, "+ "medicalLicenseNumber=?, specialty=? WHERE id=?";

	    try (Connection connection = DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql)) {
	        statement.setString(1, doctor.getName());
	        statement.setInt(2, doctor.getAge());
	        statement.setString(3, doctor.getPhoneNumber());
	        statement.setString(4, doctor.getAddress());
	        statement.setString(5, doctor.getMedicalLicenseNumber());
	        statement.setString(6, doctor.getSpecialty());
	        statement.setString(7, doctor.getId());
	        statement.executeUpdate();
	        return true;
	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}
	public Doctor findDoctorById(String id) {
	    String sql = "SELECT * FROM Doctor WHERE id=?";

	    try (Connection connection = DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql)) {
	        statement.setString(1, id);
	        ResultSet result = statement.executeQuery();

	        if (result.next()) {
	            return new Doctor(result.getString("name"),result.getString("id"),result.getInt("age"),result.getString("phoneNumber"),result.getString("address"),result.getString("medicalLicenseNumber"),result.getString("specialty"));
	        }
	        
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return null;
	}
	public ArrayList<Doctor> getAllDoctors() {
	    ArrayList<Doctor> doctors = new ArrayList<>();
	    String sql = "SELECT * FROM Doctor";
	    
	    try (Connection connection = DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql);ResultSet result = statement.executeQuery()) {

	        while (result.next()) {
	            Doctor doctor = new Doctor(result.getString("name"),result.getString("id"),result.getInt("age"),result.getString("phoneNumber"),result.getString("address"),result.getString("medicalLicenseNumber"),result.getString("specialty"));
	            doctors.add(doctor);
	        }
	        
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return doctors;
	}
	public boolean removeDoctor(String id) {
	    String sql = "DELETE FROM Doctor WHERE id=?";
	    
	    try (Connection connection = DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql)) {
	        statement.setString(1, id);
	        int rows = statement.executeUpdate();
	        return rows > 0;
	        
	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}
	
	
	
	
}
