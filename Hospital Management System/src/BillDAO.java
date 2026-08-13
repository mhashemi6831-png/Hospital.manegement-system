import java.sql.*;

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

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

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
}