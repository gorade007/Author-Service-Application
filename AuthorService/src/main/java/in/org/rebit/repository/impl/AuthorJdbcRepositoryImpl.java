package in.org.rebit.repository.impl;

import in.org.rebit.entity.Author;
import in.org.rebit.exception.AuthorNotFoundException;
import in.org.rebit.repository.AuthorRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AuthorJdbcRepositoryImpl implements AuthorRepository {

    private Connection connection;
    private PreparedStatement preparedStatement;


    public AuthorJdbcRepositoryImpl() throws SQLException , ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/author","root","root");
    }


    @Override
    public boolean create(Author authorToBeSaved) {
        try{
            String sql = "INSERT INTO author_tbl(name,email,contactNo) VALUES(?,?,?)";
            preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1,authorToBeSaved.getName());
            preparedStatement.setString(2,authorToBeSaved.getEmail());
            preparedStatement.setLong(3,authorToBeSaved.getContactNo());
            int rowsAffected = preparedStatement.executeUpdate();
            if(rowsAffected>0){
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean update(Long id, String email) throws AuthorNotFoundException {
        String sql = "UPDATE author_tbl SET email = ? WHERE id = ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, email);
            preparedStatement.setLong(2, id);

            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected > 0) {
                return true;
            } else {
                throw new AuthorNotFoundException();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Optional<Author> findById(Long id) throws AuthorNotFoundException {
        try{
            String sql = "SELECT * FROM author_tbl WHERE id=?";
            preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setLong(1,id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                Optional<Author> foundAuthor = Optional.of(new Author(resultSet.getLong(1),resultSet.getString(2),resultSet.getString(3),resultSet.getLong(4)));
                return foundAuthor;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    @Override
    public boolean delete(Long id) throws AuthorNotFoundException {
        try {
            String sql = "DELETE FROM author_tbl WHERE id=?";
            preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setLong(1,id);
            int rowsAffected = preparedStatement.executeUpdate();

            if (rowsAffected == 0) {
                throw new AuthorNotFoundException();
            }

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Optional<Author> findByName(String name) throws AuthorNotFoundException {
        try{
            String sql = "SELECT * FROM author_tbl WHERE name=?";
            preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1,name);
            ResultSet rs = preparedStatement.executeQuery();

            if(rs.next()){
                Optional<Author> foundAuthor = Optional.of(new Author(rs.getLong(1),rs.getString(2),rs.getString(3),rs.getLong(4)));
                return foundAuthor;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    @Override
    public List<Author> findAll() {
        List<Author> authors = new ArrayList<>();
        try {
            String sql = "SELECT * FROM author_tbl";
            preparedStatement = connection.prepareStatement(sql);

            ResultSet rs = preparedStatement.executeQuery();
            System.out.println(rs);

            while (rs.next()){
                authors.add(new Author(rs.getLong(1),rs.getString(2),rs.getString(3),rs.getLong(4)));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return authors;
    }
}
