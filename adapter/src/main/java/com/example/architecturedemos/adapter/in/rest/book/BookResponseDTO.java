package com.example.architecturedemos.adapter.in.rest.book;

import com.example.architecturedemos.model.book.Book;

import java.time.LocalDateTime;

public record BookResponseDTO(
        String title,
        Long authorId,
        LocalDateTime responseTime
)
{
    static BookResponseDTO fromModel(Book book)
    {
        return new BookResponseDTO(
                book.title(),
                book.author().id().value(),
                LocalDateTime.now()
        );
    }
}
