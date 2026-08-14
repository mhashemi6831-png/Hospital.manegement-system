import java.sql.*;
import java.util.ArrayList;

public class PatientDAO {
	
    public boolean addPatient(Patient patient) {
    	
        try (Connection connection = DatabaseConnection.getConnection()) {
            String getLastIdSql ="SELECT patientId FROM Patient " +"ORDER BY CAST(SUBSTRING(patientId, 2) AS INTEGER) DESC "+"LIMIT 1";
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
    public boolean updatePatient(Patient patient) {String sql = "UPDATE Patient SET name=?, id=?, age=?, phoneNumber=?, address=?, "+"bloodType=?, currentCondition=?, medicalInformation=?, "+"emergencyPhoneNumber=? WHERE patientId=?";

        try (Connection connection = DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, patient.getName());
            statement.setString(2, patient.getId());
            statement.setInt(3, patient.getAge());
            statement.setString(4, patient.getPhoneNumber());
            statement.setString(5, patient.getAddress());
            statement.setString(6, patient.getBloodType());
            statement.setString(7, patient.getCurrentCondition());
            statement.setString(8, patient.getMedicalInformation());
            statement.setString(9, patient.getEmergencyPhoneNumber());
            statement.setString(10, patient.getPatientId());
            int rows = statement.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public Patient findPatientById(String patientId) {
        String sql = "SELECT * FROM Patient WHERE patientId=?";
        
        try (Connection connection = DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, patientId);
            
            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    Patient patient = new Patient(result.getString("name"),result.getString("id"),result.getInt("age"),result.getString("phoneNumber"),result.getString("address"),result.getString("bloodType"),result.getString("currentCondition"),result.getString("medicalInformation"),result.getString("emergencyPhoneNumber"));
                    patient.setPatientId(result.getString("patientId"));
                    return patient;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    public ArrayList<Patient> getAllPatients() {
        ArrayList<Patient> patients = new ArrayList<>();
        String sql = "SELECT * FROM Patient";
        
        try (Connection connection = DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql);ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                Patient patient = new Patient(result.getString("name"),result.getString("id"),result.getInt("age"),result.getString("phoneNumber"),result.getString("address"),result.getString("bloodType"),result.getString("currentCondition"),result.getString("medicalInformation"),result.getString("emergencyPhoneNumber"));
                patient.setPatientId(result.getString("patientId"));
                patients.add(patient);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return patients;
    }
    public boolean removePatient(String patientId) {
        String sql = "DELETE FROM Patient WHERE patientId=?";

        try (Connection connection = DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, patientId);
            int rows = statement.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    
    
    
    
}
