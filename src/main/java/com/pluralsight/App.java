package com.pluralsight;

import java.sql.*;
import java.util.Scanner;

public class App {
        public static void main(String[] args) {

            if (args.length != 2) {
                System.out.println("Application needs two args to run: A username and password for the DB");
                System.exit(1);
            }
            //get the username and password
            String username = args[0];
            String password = args[1];

            //create a scanner to ask the user some questions from out menu
            Scanner myScanner = new Scanner(System.in);

            try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/northwind", username, password);

                 PreparedStatement preparedStatement = connection.prepareStatement("""
                         Select
                               ProductName,
                               UnitPrice,
                               UnitsInStock
                         FROM
                             ProductName
                         ORDER BY
                             ProductName
                         """)
            ) {
                try (ResultSet results = preparedStatement.executeQuery()) {
                    printResults(results);
                } catch (SQLException e) {
                    System.out.println("Results error");
                }
            } catch (SQLException e) {
                System.out.println("Could not get all of the products");
                System.exit(1);
            }
        }
            public static void printResults (ResultSet results){
                //get the results from the query
                System.out.printf("%-5s %-30s %-10s %-10s\n",
                        "ID", "Name", "Price", "Available");
                while (results.next()) {
                    int productID = results.getInt("productID");
                    String productName = results.getString("productName");
                    double UnitsInStock = results.getDouble("unitsInStock");
                    int unitPrice = results.getInt("UnitPrice");
                    System.out.printf("% -5d %-30s %-10.2f %-10d\n",
                            productID, productName, UnitsInStock, unitPrice);
                }
            }
        }