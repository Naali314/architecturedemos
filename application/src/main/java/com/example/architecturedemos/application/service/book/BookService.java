package com.example.architecturedemos.application.service.book;

import com.example.architecturedemos.application.port.in.author.BookUseCases;
import com.example.architecturedemos.application.port.out.persistence.book.BookRepository;
import com.example.architecturedemos.model.author.AuthorId;
import com.example.architecturedemos.model.book.Book;

import java.util.List;

public class BookService implements BookUseCases
{
    private final BookRepository repository;

    public BookService(BookRepository repository)
    {
        this.repository = repository;
    }

    @Override
    public List<Book> getByAuthor(AuthorId authorId)
    {
        return repository.getByAuthor(authorId);
    }
}
