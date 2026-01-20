package library;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Database {
    public static Connection connect() {
        Connection conn = null;
        try {
            String url = "jdbc:sqlite:library.db";
            conn = DriverManager.getConnection(url);

            Statement stmt = conn.createStatement();
            stmt.execute("CREATE TABLE IF NOT EXISTS users(id INTEGER PRIMARY KEY AUTOINCREMENT, username TEXT, password TEXT)");
            stmt.execute("CREATE TABLE IF NOT EXISTS books(id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT, author TEXT, category TEXT, available INTEGER)");

        } catch (Exception e) {
            System.out.println(e);
        }
        return conn;
    }
}
