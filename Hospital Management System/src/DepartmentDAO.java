import java.sql.*;
import java.util.ArrayList;

public class DepartmentDAO {

    public boolean addDoctor(Department department, Doctor doctor) {
        String sql = "INSERT INTO DepartmentDoctors (departmentName, id) VALUES (?, ?)";

        try (Connection connection= DatabaseConnection.getConnection();PreparedStatement statement= connection.prepareStatement(sql)) {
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

        try (Connection connection= DatabaseConnection.getConnection();PreparedStatement statement= connection.prepareStatement(sql)) {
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
        try (Connection connection= DatabaseConnection.getConnection();PreparedStatement statement= connection.prepareStatement(sql)) {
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
    public Department findDepartmentByName(String departmentName) {
        String sql = "SELECT * FROM Department WHERE departmentName=?";
        try (Connection connection= DatabaseConnection.getConnection();PreparedStatement statement=connection.prepareStatement(sql)) {
            statement.setString(1, departmentName);

            try (ResultSet result=statement.executeQuery()) {

                if (result.next()) {Department department= new Department(result.getString("departmentName"),result.getInt("capacity"),result.getInt("budget"));
                    return department;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    public ArrayList<Department> getAllDepartments() {
        ArrayList<Department> departments = new ArrayList<>();
        String sql = "SELECT * FROM Department";

        try (Connection connection = DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql);ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                Department department = new Department(result.getString("departmentName"),result.getInt("capacity"),result.getInt("budget"));
                departments.add(department);
            }  
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return departments;
    }
    public void loadDoctors(Department department) {
        String sql = "SELECT id FROM DepartmentDoctors WHERE  departmentName=?";
        
        try (Connection connection = DatabaseConnection.getConnection(); PreparedStatement statement= connection.prepareStatement(sql)) {
            statement.setString(1, department.getDepartmentName());
            
            try (ResultSet result = statement.executeQuery()) {DoctorDAO doctorDAO = new DoctorDAO();
                while (result.next()) {
                    Doctor doctor= doctorDAO.findDoctorById(result.getString("id"));
                    
                    if (doctor != null && !department.hasDoctor(doctor)) {
                        department.addDoctor(doctor);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void loadPatients(Department department) {
        String sql = "SELECT patientId FROM DepartmentPatients WHERE departmentName=?";
        
        try (Connection connection=DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql)) {
        	statement.setString(1, department.getDepartmentName());

            try (ResultSet result=statement.executeQuery()) {PatientDAO patientDAO= new PatientDAO();

                while (result.next()) {
                	Patient patient=patientDAO.findPatientById(result.getString("patientId"));

                    if (patient != null && !department.hasPatient(patient)) {
                    	department.addPatient(patient);
                    }
                }
            }
        } catch (SQLException e) {
        	e.printStackTrace();
        }
    }
    
}