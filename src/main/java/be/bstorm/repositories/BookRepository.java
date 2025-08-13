package be.bstorm.repositories;

import be.bstorm.entities.Author;
import be.bstorm.entities.Book;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static be.bstorm.utils.ConnectionUtils.getConnection;

public class BookRepository extends BaseRepository<Book,String>{

    public BookRepository() {
        super("book","isbn",false);
    }

    public List<Book> findAllWithAuthor() {

        try(Connection conn = getConnection()) {

            String query = "SELECT * FROM book LEFT JOIN author ON book.author_id=author.id";

            PreparedStatement ps = conn.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            List<Book> books = new ArrayList<>();

            while (rs.next()) {
                books.add(buildFullBook(rs));
            }

            return books;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected Book buildEntity(ResultSet rs) throws SQLException {
        return new Book(
                rs.getString("isbn"),
                rs.getString("title"),
                rs.getString("description"),
                rs.getInt("author_id")
        );
    }

    private Book buildFullBook(ResultSet rs) throws SQLException {
        Book book = buildEntity(rs);
        book.setAuthor(buildAuthor(rs));
        return book;
    }

    private Author buildAuthor(ResultSet rs) throws SQLException {
        Integer id = rs.getInt("author_id");
        String firstName = rs.getString("firstname");
        String lastName = rs.getString("lastname");
        LocalDate birthdate = rs.getDate("birthdate").toLocalDate();
        return new Author(id,firstName,lastName,birthdate);
    }
}
