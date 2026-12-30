package com.example.architecturedemos.model.author;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.experimental.Accessors;

@Data
@Accessors(fluent = true)
@RequiredArgsConstructor
@AllArgsConstructor
public class Author
{
    private final AuthorId id;
    private String name;
//    private List<Book> books;!!!
}
