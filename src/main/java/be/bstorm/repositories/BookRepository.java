package be.bstorm.repositories;

import be.bstorm.entities.Book;
import be.bstorm.utils.ConnectionUtils;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookRepository {

    public List<Book> findAll() {

        try(Connection conn = ConnectionUtils.getConnection()){

            String query = "select * from book";

            PreparedStatement ps = conn.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            List<Book> books = new ArrayList<Book>();

            while (rs.next()){
                books.add(this.buildBook(rs));
            }

            conn.close();

            return books;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Book findById(Integer id) {

        try (Connection conn = ConnectionUtils.getConnection()){

            String query = "select * from book where id = ?";

            PreparedStatement ps = conn.prepareStatement(query);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(!rs.next()){
                throw new RuntimeException("Book not found");
            }

            conn.close();

            return this.buildBook(rs);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Integer add(Book book) {

        try(Connection conn = ConnectionUtils.getConnection()){

            String query = "insert into book(isbn,title,description,author_id) values(?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, book.getIsbn());
            ps.setString(2, book.getTitle());
            ps.setString(3, book.getDescription());
            ps.setInt(4, book.getAuthorId());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if(!rs.next()){
                throw new RuntimeException("Book insert failed");
            }

            conn.close();

            return rs.getInt("id");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean update(Integer id, Book book) {

        try(Connection conn = ConnectionUtils.getConnection()){

            String query = "update book set title = ?, description = ?, author_id = ? where id = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getDescription());
            ps.setInt(3, book.getAuthorId());
            ps.setInt(4, id);

            return ps.executeUpdate() == 1;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // Exo
    public boolean delete(Integer id) {
        return false;
    }

    private Book buildBook(ResultSet rs) throws SQLException {
        return new Book(
                rs.getInt("id"),
                rs.getString("isbn"),
                rs.getString("title"),
                rs.getString("description"),
                rs.getInt("author_id")
        );
    }
}
