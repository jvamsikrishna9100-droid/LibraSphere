package com.LMS.Project;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BookDAO {

	public void addBook(Book book) {

	    String sql = "INSERT INTO books (bid, title, author, price) VALUES (?, ?, ?, ?)";

	    try {

	        Connection con = DBConnection.getConnection();

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setInt(1, book.getBookId());
	        ps.setString(2, book.getTitle());
	        ps.setString(3, book.getAuthor());
	        ps.setDouble(4, book.getPrice());

	        int result = ps.executeUpdate();

	        if (result > 0) {
	            System.out.println("Book Added Successfully!");
	        }

	        ps.close();
	        con.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
//	public void displayAllBooks() {
//
//		String sql = "SELECT * FROM books";
//	}
	
	public void displayAllBooks() {

	    String sql = "SELECT * FROM books";

	    try {

	        Connection con = DBConnection.getConnection();

	        PreparedStatement ps = con.prepareStatement(sql);

	        ResultSet rs = ps.executeQuery();

	        System.out.println("========== BOOK DETAILS ==========");

	        while (rs.next()) {

	            System.out.println("Book ID: " + rs.getInt("bid"));
	            System.out.println("Title: " + rs.getString("title"));
	            System.out.println("Author: " + rs.getString("author"));
	            System.out.println("Price: " + rs.getDouble("price"));

	            System.out.println("--------------------------------");
	        }

	        rs.close();
	        ps.close();
	        con.close();

	    } catch (Exception e) {

	        e.printStackTrace();
	    }
	}

//	public void searchBookById(int bid) {
//
//		String sql = "SELECT * FROM books WHERE bid = ?";
//	}
	
	public void searchBookById(int bid) {

	    String sql = "SELECT * FROM books WHERE bid = ?";

	    try {

	        Connection con = DBConnection.getConnection();

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setInt(1, bid);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {

	            System.out.println("========== BOOK FOUND ==========");

	            System.out.println("Book ID: " + rs.getInt("bid"));
	            System.out.println("Title: " + rs.getString("title"));
	            System.out.println("Author: " + rs.getString("author"));
	            System.out.println("Price: " + rs.getDouble("price"));

	        } else {

	            System.out.println("Book Not Found!");
	        }

	        rs.close();
	        ps.close();
	        con.close();

	    } catch (Exception e) {

	        e.printStackTrace();
	    }
	}

	public void updateBookPrice(int bid, double price) {

	    String sql = "UPDATE books SET price = ? WHERE bid = ?";

	    try {

	        Connection con = DBConnection.getConnection();

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setDouble(1, price);
	        ps.setInt(2, bid);

	        int result = ps.executeUpdate();

	        if (result > 0) {
	            System.out.println("Book Price Updated Successfully!");
	        } else {
	            System.out.println("Book Not Found!");
	        }

	        ps.close();
	        con.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	public void deleteBook(int bid) {

		String sql = "DELETE FROM books WHERE bid = ?";

		try {
			Connection con = DBConnection.getConnection();

			PreparedStatement ps = con.prepareStatement(sql);

			ps.setInt(1, bid);

			int result = ps.executeUpdate();

			if (result > 0) {
				System.out.println("Book Deleted Successfully!");
			} else {
				System.out.println("Book Not Found!");
			}

			ps.close();
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}