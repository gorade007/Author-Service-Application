package in.org.rebit.repository.impl;

import in.org.rebit.entity.Author;
import in.org.rebit.exception.AuthorNotFoundException;
import in.org.rebit.repository.AuthorRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class AuthorCollectionImpl implements AuthorRepository {

    private List<Author> authors;

    public AuthorCollectionImpl() {
        this.authors = new ArrayList<>();
    }


    @Override
    public boolean create(Author author) {
        this.authors.add(author);
        return true;
    }

    @Override
    public boolean update(Long id, String email) throws AuthorNotFoundException {
        for (Author author : authors) {
            if (author.getId().equals(id)) {
                author.setEmail(email);
                return true;
            }
        }
        throw new AuthorNotFoundException();
    }

    @Override
    public Optional<Author> findById(Long id) throws AuthorNotFoundException {
        return authors.stream()
                .filter(author -> author.getId().equals(id))
                .findFirst();
    }

    @Override
    public boolean delete(Long id) throws AuthorNotFoundException {
        Optional<Author> authorOpt = findById(id);
        if (authorOpt.isPresent()) {
            authors.remove(authorOpt.get());
            return true;
        }
        throw new AuthorNotFoundException();
    }

    @Override
    public Optional<Author> findByName(String name) throws AuthorNotFoundException {
        return authors.stream()
                .filter(author -> author.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    @Override
    public List<Author> findAll() {
        return this.authors;
    }
}
