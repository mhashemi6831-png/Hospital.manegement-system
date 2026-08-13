import java.sql.*;

public class DepartmentDAO {

    public boolean addDoctor(Department department, Doctor doctor) {
        String sql = "INSERT INTO DepartmentDoctors (departmentName, id) VALUES (?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql)) {
        	
            statement.setString(1, department.getDepartmentName());
            statement.setString(2, doctor.getId());
            statement.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean removeDoctor(Department department, Doctor doctor) {
        String sql = "DELETE FROM DepartmentDoctors WHERE departmentName = ? AND id = ?";

        try (Connection connection = DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, department.getDepartmentName());
            statement.setString(2, doctor.getId());
            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean addPatient(Department department, Patient patient) {
        String sql = "INSERT INTO DepartmentPatients (departmentName, patientId) VALUES (?, ?)";
        
        try (Connection connection = DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, department.getDepartmentName());
            statement.setString(2, patient.getPatientId());
            statement.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean removePatient(Department department, Patient patient) {
        String sql = "DELETE FROM DepartmentPatients WHERE departmentName = ? AND patientId = ?";
        
        try (Connection connection = DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, department.getDepartmentName());
            statement.setString(2, patient.getPatientId());
            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
}