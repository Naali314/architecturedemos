package com.example.architecturedemos.model.book;

import com.example.architecturedemos.model.author.Author;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;

@Data
@Accessors(fluent = true)
@RequiredArgsConstructor
@AllArgsConstructor
public class Book
{
    private final BookId id;
    private String title;
    private Author author;
}
