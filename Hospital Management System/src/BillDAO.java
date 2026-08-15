import java.sql.*;
import java.util.ArrayList;

public class BillDAO {
	
    public boolean addBill(Bill bill) {
    	
        try (Connection connection = DatabaseConnection.getConnection()) {
            String getLastIdSql ="SELECT billId FROM Bill "+"ORDER BY CAST(SUBSTRING(billId, 2) AS UNSIGNED) DESC "+"LIMIT 1";
            int nextid = 1;
            try (PreparedStatement statement =connection.prepareStatement(getLastIdSql);ResultSet resultSet = statement.executeQuery()) {
            	
                if (resultSet.next()) {
                    String lastId = resultSet.getString("billId");
                    int lastNumber = Integer.parseInt(lastId.substring(1));
                    nextid = lastNumber + 1;
                }
            }
            Bill.setNextid(nextid);
            bill.setBillId(
                    "B" + String.format("%03d", nextid)
            );

            String sql =
                    "INSERT INTO Bill " +
                    "(billId, patientId, departmentName, amount, paymentStatus) " +
                    "VALUES (?, ?, ?, ?, ?)";

            try (PreparedStatement statement =connection.prepareStatement(sql)) {
                statement.setString(1, bill.getBillId());
                statement.setString(2, bill.getPatient().getPatientId());
                statement.setString(3, bill.getDepartment().getDepartmentName());
                statement.setInt(4, bill.getAmount());
                statement.setString(5, bill.getPaymentStatus());
                statement.executeUpdate();
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        
    }
    public ArrayList<Bill> getPatientBill(String patientId) {
        ArrayList<Bill> bills = new ArrayList<>();
        String sql = "SELECT * FROM Bill WHERE patientId=?";
        
        try (Connection connection = DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, patientId);
            
            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {
                    Patient patient = new PatientDAO().findPatientById(result.getString("patientId"));
                    Department department = new DepartmentDAO().findDepartmentByName(result.getString("departmentName"));

                    if (patient != null && department != null) {
                        Bill bill = new Bill(patient, department);
                        bill.setBillId(result.getString("billId"));
                        bill.setAmount(result.getInt("amount"));
                        bill.setPaymentStatus(result.getString("paymentStatus"));

                        if (result.getDate("paymentDay") != null) {
                            bill.setPaymentDay(result.getDate("paymentDay").toLocalDate());
                        }
                        bills.add(bill);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bills;
    }
    public ArrayList<Bill> getBills() {
        ArrayList<Bill> bills = new ArrayList<>();
        String sql = "SELECT * FROM Bill";
        
        try (Connection connection = DatabaseConnection.getConnection();PreparedStatement statement = connection.prepareStatement(sql);ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                Patient patient = new PatientDAO().findPatientById(result.getString("patientId"));
                Department department = new DepartmentDAO().findDepartmentByName(result.getString("departmentName"));

                if (patient != null && department != null) {
                    Bill bill = new Bill(patient, department);
                    bill.setBillId(result.getString("billId"));
                    bill.setAmount(result.getInt("amount"));
                    bill.setPaymentStatus(result.getString("paymentStatus"));

                    if (result.getDate("paymentDay") != null) {
                        bill.setPaymentDay(result.getDate("paymentDay").toLocalDate());
                    }
                    bills.add(bill);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bills;
    }
    public boolean updateBillPayment(Bill bill) {
        String sql = "UPDATE Bill SET paymentStatus = ?, paymentDay = ? WHERE billId = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, bill.getPaymentStatus());
            statement.setObject(2, bill.getPaymentDay());
            statement.setString(3, bill.getBillId());
            int rowAffected = statement.executeUpdate();
            return rowAffected > 0;
        }catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    
}