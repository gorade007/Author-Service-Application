package in.org.rebit.repository;

import in.org.rebit.entity.Author;
import in.org.rebit.exception.AuthorNotFoundException;

import java.util.List;
import java.util.Optional;

public interface AuthorRepository {

    public boolean create(Author author);

    public boolean update(Long id ,String email) throws AuthorNotFoundException;

    public Optional<Author> findById(Long id) throws AuthorNotFoundException;

    public boolean delete(Long id) throws AuthorNotFoundException;

    public Optional<Author> findByName(String name) throws AuthorNotFoundException;


    public List<Author> findAll();
}
