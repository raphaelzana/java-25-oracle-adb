package com.example.demo;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import oracle.ucp.jdbc.PoolDataSourceFactory;
import oracle.ucp.jdbc.PoolDataSource;

public class ADBQuickStart {

    public static void main(String[] args) throws Exception {
        final String DB_URL = System.getenv("DB_URL");
        final String DB_USER = System.getenv("DB_USER");
        final String DB_PASSWORD = System.getenv("DB_PASSWORD");
        final String CONN_FACTORY_CLASS_NAME="oracle.jdbc.pool.OracleDataSource";

        PoolDataSource pds = PoolDataSourceFactory.getPoolDataSource();
        pds.setConnectionFactoryClassName(CONN_FACTORY_CLASS_NAME);
        pds.setURL(DB_URL);
        pds.setUser(DB_USER);
        pds.setPassword(DB_PASSWORD);
        pds.setConnectionPoolName("JDBC_UCP_POOL");
        pds.setInitialPoolSize(5);
        pds.setMinPoolSize(10);
        pds.setMaxPoolSize(250);

        try (Connection conn = pds.getConnection()) {
            System.out.println("Available connections after checkout: " + pds.getAvailableConnectionsCount());
            System.out.println("Borrowed connections after checkout: " + pds.getBorrowedConnectionsCount());
            doSQLWork(conn);
        } catch (SQLException e) {
            System.out.println("ADBQuickStart - doSQLWork()- SQLException occurred : " + e.getMessage());
        }

        System.out.println("Available connections after checkin: " + pds.getAvailableConnectionsCount());
        System.out.println("Borrowed connections after checkin: " + pds.getBorrowedConnectionsCount());
    }

    private static void doSQLWork(Connection conn) throws SQLException {
        String queryStatement = "SELECT CUST_ID, CUST_FIRST_NAME, CUST_LAST_NAME, CUST_CITY,"
                + "CUST_CREDIT_LIMIT FROM SH.CUSTOMERS WHERE ROWNUM < 20 order by CUST_ID";

        System.out.println("\n Query is " + queryStatement);

        conn.setAutoCommit(false);
        try (Statement statement = conn.createStatement();
             ResultSet resultSet = statement.executeQuery(queryStatement)) {
            System.out.println(String.join(" ", "\nCUST_ID", "CUST_FIRST_NAME",
                    "CUST_LAST_NAME", "CUST_CITY", "CUST_CREDIT_LIMIT"));
            System.out.println("-----------------------------------------------------------");
            while (resultSet.next()) {
                System.out.println(resultSet.getString(1) + " " + resultSet.getString(2) + " " +
                        resultSet.getString(3)+ " " + resultSet.getString(4) + " " +
                        resultSet.getInt(5));
            }
            System.out.println("\nCongratulations! You have successfully used Oracle Autonomous Database\n");
        }
    }
}