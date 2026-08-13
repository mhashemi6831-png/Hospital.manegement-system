import java.sql.*;

public class PatientDAO {

	public boolean addPatient(Patient patient) {
		String sql = "INSERT INTO Patient (patientId, name, id, age, phoneNumber, address, bloodType, currentCondition, medicalInformation, emergencyPhoneNumber) "+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
		
		try (Connection connection = DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql)) {
			
			statement.setString(1, patient.getPatientId());
			statement.setString(2, patient.getName());
			statement.setString(3, patient.getId());
			statement.setInt(4, patient.getAge());
			statement.setString(5, patient.getPhoneNumber());
			statement.setString(6, patient.getAddress());
			statement.setString(7, patient.getBloodType());
			statement.setString(8, patient.getCurrentCondition());
			statement.setString(9, patient.getMedicalInformation());
			statement.setString(10, patient.getEmergencyPhoneNumber());
			statement.executeUpdate();	
			return true;
			}
			catch (SQLException e) {
			    e.printStackTrace();
			    return false;
			}
	}
	
}
