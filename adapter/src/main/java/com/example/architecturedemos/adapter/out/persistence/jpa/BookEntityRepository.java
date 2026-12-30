package com.example.architecturedemos.adapter.out.persistence.jpa;

import com.example.architecturedemos.application.port.out.persistence.book.BookRepository;
import com.example.architecturedemos.model.author.AuthorId;
import com.example.architecturedemos.model.book.Book;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BookEntityRepository implements BookRepository
{
    // das sind mir sehr viele Repository-Schichten, die jeweils unterschiedliche Anwendungsgründe haben ôwo
    private final BookEntityJpaRepository repository;

    public BookEntityRepository(BookEntityJpaRepository repository)
    {
        this.repository = repository;
    }

    @Override
    public List<Book> getByAuthor(AuthorId authorId)
    {
        return BookMapper.toModel(repository.findByAuthorId(authorId.value()));
    }
}
