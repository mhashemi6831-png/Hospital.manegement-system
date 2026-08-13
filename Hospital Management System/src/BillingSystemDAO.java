import java.sql.*;

public class BillingSystemDAO {

    public boolean updateBillingSystem(BillingSystem billingSystem) {

        String sql = "UPDATE BillingSystem SET hospitalBudget = ?, totalIncome = ?, " +
                     "emergencyIncome = ?, inPatientIncome = ?, spacialtyIncome = ? " +
                     "WHERE id = 1";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, billingSystem.getHospitalBudget());
            statement.setInt(2, billingSystem.getTotalIncome());
            statement.setInt(3, billingSystem.getEmergencyIncome());
            statement.setInt(4, billingSystem.getInPatientIncome());
            statement.setInt(5, billingSystem.getSpacialtyIncome());

            statement.executeUpdate();

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean loadBillingSystem(BillingSystem billingSystem) {

        String sql = "SELECT hospitalBudget, totalIncome, emergencyIncome, " +
                     "inPatientIncome, spacialtyIncome " +
                     "FROM BillingSystem WHERE id = 1";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            if (resultSet.next()) {

                billingSystem.setHospitalBudget(
                    resultSet.getInt("hospitalBudget")
                );

                billingSystem.setTotalIncome(
                    resultSet.getInt("totalIncome")
                );

                billingSystem.setEmergencyIncome(
                    resultSet.getInt("emergencyIncome")
                );

                billingSystem.setInPatientIncome(
                    resultSet.getInt("inPatientIncome")
                );

                billingSystem.setSpacialtyIncome(
                    resultSet.getInt("spacialtyIncome")
                );

                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}