package in.org.rebit.service.impl;

import in.org.rebit.entity.Author;
import in.org.rebit.exception.AuthorNotFoundException;
import in.org.rebit.repository.AuthorRepository;
import in.org.rebit.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorServiceImpl implements AuthorService {

    @Autowired
    private AuthorRepository repo;

    @Override
    public boolean create(Author author) {
        return this.repo.create(author);
    }

    @Override
    public boolean update(Long id ,String email) throws AuthorNotFoundException {
        //return this.repo.update(email);
        return this.repo.update(id,email);
    }

    @Override
    public Optional<Author> findById(Long id) throws AuthorNotFoundException {
        return this.repo.findById(id);
    }

    @Override
    public boolean delete(Long id) throws AuthorNotFoundException {
        return this.repo.delete(id);
    }

    @Override
    public Optional<Author> findByName(String name) throws AuthorNotFoundException {
        return this.repo.findByName(name);
    }

    @Override
    public List<Author> findAll() throws AuthorNotFoundException {
        return this.repo.findAll();
    }
}
