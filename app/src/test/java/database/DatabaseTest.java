package database;
import static org.junit.Assert.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;

public class DatabaseTest {

    private static Connection connection;
    private static Database database;

    @BeforeClass
    public static void setUpBeforeClass() throws Exception {
        // Open a connection with the database
        connection = DriverManager.getConnection(
                "jdbc:mysql://localhost/cookbook_test?user=root&password=12345678&useSSL=false");

        // Create a new Database object
        database = new Database();

        // Set the connection for the Database object
        database.connection = connection;
    }

    @AfterClass
    public static void tearDownAfterClass() throws Exception {
        // Close the connection with the database
        connection.close();
    }

    @Test
    public void testSaveWeeklyDinnerToDatabase() throws SQLException {
        // Prepare test data
        ArrayList<Dinner> weeklyDinnerList = new ArrayList<>(Arrays.asList(
                new Dinner(LocalDate.of(2023, 5, 8), new Recipe("Spaghetti")),
                new Dinner(LocalDate.of(2023, 5, 10), new Recipe("Roast chicken"))
        ));
        String username = "testuser";

        // Call the method under test
        database.saveWeeklyDinnerToDatabase(weeklyDinnerList, username);

        // Check the results
        // Use a SQL query to get the data from the WeekMenuRecipe table
        String sql = "SELECT COUNT(*) FROM WeekMenuRecipe WHERE weekmenu_id = ?";
        java.sql.PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, database.getUserId(username));
        java.sql.ResultSet result = statement.executeQuery();
        assertTrue(result.next());
        assertEquals(2, result.getInt(1));

        // Close the result set and statement
        result.close();
        statement.close();
    }

    @Test
    public void testLoadWeeklyDinnerListFromDatabase() {
        // Prepare test data
        String username = "testuser";
        database.saveWeeklyDinnerToDatabase(new ArrayList<>(Arrays.asList(
                new Dinner(LocalDate.of(2023, 5, 8), new Recipe("Spaghetti")),
                new Dinner(LocalDate.of(2023, 5, 10), new Recipe("Roast chicken"))
        )), username);

        // Call the method under test
        ArrayList<Dinner> weeklyDinnerList = database.loadWeeklyDinnerListFromDatabase(username);

        // Check the results
        assertEquals(2, weeklyDinnerList.size());
        assertEquals(LocalDate.of(2023, 5, 8), weeklyDinnerList.get(0).getDate());
        assertEquals(LocalDate.of(2023, 5, 10), weeklyDinnerList.get(1).getDate());
        assertEquals("Spaghetti", weeklyDinnerList.get(0).getRecipes().get(0).getName());
        assertEquals("Roast chicken", weeklyDinnerList.get(1).getRecipes().get(0).getName());
    }

}
