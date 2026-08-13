import java.sql.*;

public class PatientDAO {
	
    public boolean addPatient(Patient patient) {
    	
        try (Connection connection = DatabaseConnection.getConnection()) {
            String getLastIdSql ="SELECT patientId FROM Patient " +"ORDER BY CAST(SUBSTRING(patientId, 2) AS UNSIGNED) DESC "+"LIMIT 1";
            int nextId = 1;

            try (PreparedStatement statement = connection.prepareStatement(getLastIdSql);ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    String lastId = resultSet.getString("patientId");
                    int lastNumber = Integer.parseInt(lastId.substring(1));
                    nextId = lastNumber + 1;
                }
            }
            Patient.setNextId(nextId);
            patient.setPatientId("P" + String.format("%03d", nextId));
            String sql ="INSERT INTO Patient " +"(patientId, name, id, age, phoneNumber, address, " +"bloodType, currentCondition, medicalInformation, " +"emergencyPhoneNumber) " +"VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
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
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
