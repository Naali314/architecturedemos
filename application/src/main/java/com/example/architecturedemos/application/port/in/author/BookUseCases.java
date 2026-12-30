package com.example.architecturedemos.application.port.in.author;

import com.example.architecturedemos.model.author.AuthorId;
import com.example.architecturedemos.model.book.Book;

import java.util.List;

public interface BookUseCases
{
    List<Book> getByAuthor(AuthorId authorId);
}
