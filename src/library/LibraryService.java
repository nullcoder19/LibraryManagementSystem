package library;

import java.sql.*;
import java.util.*;

public class LibraryService {
    Connection conn = Database.connect();

    public void register(String username, String password) throws Exception {
        PreparedStatement ps = conn.prepareStatement("INSERT INTO users(username,password) VALUES(?,?)");
        ps.setString(1, username);
        ps.setString(2, password);
        ps.execute();
    }

    public User login(String username, String password) throws Exception {
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM users WHERE username=? AND password=?");
        ps.setString(1, username);
        ps.setString(2, password);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) return new User(rs.getInt("id"), rs.getString("username"));
        return null;
    }

    public void addBook(String title, String author, String category) throws Exception {
        PreparedStatement ps = conn.prepareStatement("INSERT INTO books(title,author,category,available) VALUES(?,?,?,1)");
        ps.setString(1, title);
        ps.setString(2, author);
        ps.setString(3, category);
        ps.execute();
    }

    public List<Book> viewBooks() throws Exception {
        List<Book> list = new ArrayList<>();
        ResultSet rs = conn.createStatement().executeQuery("SELECT * FROM books");
        while (rs.next()) {
            list.add(new Book(rs.getInt("id"), rs.getString("title"), rs.getString("author"), rs.getString("category"), rs.getInt("available")));
        }
        return list;
    }

    public List<Book> recommendBooks(String category) throws Exception {
        List<Book> list = new ArrayList<>();
        PreparedStatement ps = conn.prepareStatement("SELECT * FROM books WHERE category=? AND available=1");
        ps.setString(1, category);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new Book(rs.getInt("id"), rs.getString("title"), rs.getString("author"), rs.getString("category"), rs.getInt("available")));
        }
        return list;
    }
}
