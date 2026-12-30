package com.example.architecturedemos.adapter.out.persistence.jpa;

import com.example.architecturedemos.model.author.Author;
import com.example.architecturedemos.model.author.AuthorId;
import com.example.architecturedemos.model.book.Book;

final class AuthorMapper
{
    private AuthorMapper()
    {
    }

    static AuthorEntity toEntity(Author author)
    {
        AuthorEntity authorEntity = new AuthorEntity();
        authorEntity.setId(author.id().value());
        authorEntity.setName(author.name());

        return authorEntity;
    }

    static BookEntity toEntity(AuthorEntity authorEntity, Book book)
    {
        BookEntity bookEntity = new BookEntity();
        bookEntity.setId(book.id().value());
        bookEntity.setTitle(book.title());
        bookEntity.setAuthor(authorEntity);

        return bookEntity;
    }

    static Author toModel(AuthorEntity entity)
    {
        AuthorId id = new AuthorId(entity.getId());
        String name = entity.getName();

        return new Author(id, name);
    }
}
