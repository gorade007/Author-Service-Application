package in.org.rebit.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private Long contactNo;

    public Author() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getContactNo() {
        return contactNo;
    }

    public void setContactNo(Long contactNo) {
        this.contactNo = contactNo;
    }

    public Author(String name, String email, Long contactNo) {
        this.name = name;
        this.email = email;
        this.contactNo = contactNo;
    }

    public Author(Long id, String name, String email, Long contactNo) { //This Constructor specially for JDBC Repository Impl
        this.id = id;
        this.name = name;
        this.email = email;
        this.contactNo = contactNo;
    }

    @Override
    public String toString() {
        return """
        ┌────────────────────────────┐
        │        Author Info         │
        └────────────────────────────┘
        ID        : %d
        Name      : %s
        Email     : %s
        Contact No: %s
        """.formatted(id, name, email, contactNo);
    }
}
