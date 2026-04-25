package db;

import java.sql.*;

import lombok.SneakyThrows;

public class DbManager {
    private static final String URL = "jdbc:sqlite:test_results.db";


    @SneakyThrows
    public static void createNewTable() {
        String sql = "CREATE TABLE IF NOT EXISTS test_results ("
                + " id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + " test_name TEXT UNIQUE,"
                + " status TEXT CHECK(status IN ('PASSED', 'FAILED')),"
                + " execution_time DATETIME DEFAULT CURRENT_TIMESTAMP"
                + ");";



        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement() ) {
            stmt.execute(sql);
        }
    }

    @SneakyThrows
    public static void saveTestResult(String testName, String status) {
        String upsertSql = "INSERT INTO test_results (test_name, status, execution_time) " +
                "VALUES (?, ?, CURRENT_TIMESTAMP) " +
                "ON CONFLICT(test_name) DO UPDATE SET " +
                "status = excluded.status, " +
                "execution_time = excluded.execution_time;";

        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement pstmt = conn.prepareStatement(upsertSql)) {

            pstmt.setString(1, testName);
            pstmt.setString(2, status);
            int rows =pstmt.executeUpdate();
            System.out.println(rows);
        }catch (Exception e){
            System.out.println(e);
        }

    }

}
