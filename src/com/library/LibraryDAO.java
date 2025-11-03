package com.library;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class LibraryDAO {

    void addBook(String title, String author) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("INSERT INTO books(title,author) VALUES(?,?)");
            ps.setString(1, title);
            ps.setString(2, author);
            ps.executeUpdate();
            System.out.println("✅ Book added!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void viewBooks() {
        try (Connection con = DBConnection.getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM books");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getString(3) + " | Issued: " + rs.getBoolean(4));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void issueBook(int id) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("UPDATE books SET issued=TRUE WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("📘 Book issued!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void returnBook(int id) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("UPDATE books SET issued=FALSE WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("📗 Book returned!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void deleteBook(int id) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM books WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("🗑️ Book deleted!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
