package be.bstorm.repositories;

import be.bstorm.entities.Author;

import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthorRepository extends BaseRepository<Author,Integer> {

    public AuthorRepository() {
        super("author", "id",true);
    }

    @Override
    protected Author buildEntity(ResultSet rs) throws SQLException {
        return new Author(
                rs.getInt("id"),
                rs.getString("firstname"),
                rs.getString("lastname"),
                rs.getDate("birthdate").toLocalDate()
        );
    }
}
