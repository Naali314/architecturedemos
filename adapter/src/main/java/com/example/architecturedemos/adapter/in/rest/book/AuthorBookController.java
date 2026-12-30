package com.example.architecturedemos.adapter.in.rest.book;

import com.example.architecturedemos.application.port.in.author.BookUseCases;
import com.example.architecturedemos.model.author.AuthorId;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = AuthorController.BASE_PATH)
public class AuthorBookController
{
    private final BookUseCases useCases;

    public AuthorBookController(BookUseCases bookUseCases)
    {
        this.useCases = bookUseCases;
    }

    @GetMapping
    public void test()
    {
        System.out.println("hello");
    }

    @GetMapping(path = AuthorController.COMPONENT_PATH + BookController.BASE_PATH)
    @ResponseStatus(HttpStatus.OK)
    public List<BookResponseDTO> getByAuthor(@PathVariable Long authorId)
    {
        return useCases.getByAuthor(new AuthorId(authorId))
                .stream()
                .map(BookResponseDTO::fromModel)
                .toList();
    }
}
