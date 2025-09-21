package in.org.rebit.repository.impl;

import in.org.rebit.entity.Author;
import in.org.rebit.exception.AuthorNotFoundException;
import in.org.rebit.repository.AuthorRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AuthorJpaRepositoryImpl implements AuthorRepository {

    @PersistenceContext
    private EntityManager em;


    @Override
    public boolean create(Author author) {
        em.persist(author);
        return true;
    }

    @Override
    public boolean update(Long id ,String email) throws AuthorNotFoundException {
        Author foundAuthor = em.find(Author.class, id);
        if (foundAuthor == null) {
            throw new AuthorNotFoundException();
        }
        foundAuthor.setEmail(email);
        em.merge(foundAuthor);
        return true;
    }

    @Override
    public Optional<Author> findById(Long id) {
        Author author = em.find(Author.class,id);
        return Optional.ofNullable(author);
    }

    @Override
    public boolean delete(Long id) {
        em.remove(em.find(Author.class,id));
        return true;
    }

    @Override
    public Optional<Author> findByName(String name) {
        Author author = em.find(Author.class,name);
        return Optional.ofNullable(author);
    }

    @Override
    public List<Author> findAll() {
        String jpql = "FROM Author";
        TypedQuery<Author> query = em.createQuery(jpql, Author.class);
        List<Author> authors = query.getResultList();
        return authors;
    }
}
