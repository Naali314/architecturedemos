package com.example.architecturedemos.application.port.out.persistence.book;

import com.example.architecturedemos.model.author.AuthorId;
import com.example.architecturedemos.model.book.Book;

import java.util.List;

public interface BookRepository
{
    List<Book> getByAuthor(AuthorId authorId);
}
