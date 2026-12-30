package com.example.architecturedemos.adapter.out.persistence.jpa;

import com.example.architecturedemos.model.book.Book;
import com.example.architecturedemos.model.book.BookId;

import java.util.List;

final class BookMapper
{
    private BookMapper()
    {
    }

    static BookEntity toEntity(Book book)
    {
        BookEntity entity = new BookEntity();
        entity.setId(book.id().value());
        entity.setTitle(book.title());

        AuthorEntity author = new AuthorEntity();
        author.setId(book.author().id().value());
        author.setName(book.author().name());
//        author.setBooks(book.author().books().get(0).author());
        entity.setAuthor(author);

        return entity;
    }

    public static List<Book> toModel(List<BookEntity> entities)
    {
        return entities.stream().map(BookMapper::toModel).toList();
    }

    static Book toModel(BookEntity entity)
    {
        return new Book(
                new BookId(entity.getId()),
                entity.getTitle(),
                AuthorMapper.toModel(entity.getAuthor())
        );
    }
}
