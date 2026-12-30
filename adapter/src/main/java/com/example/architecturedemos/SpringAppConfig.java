package com.example.architecturedemos;

import com.example.architecturedemos.application.port.in.author.BookUseCases;
import com.example.architecturedemos.application.port.out.persistence.book.BookRepository;
import com.example.architecturedemos.application.service.book.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringAppConfig
{
    @Autowired
    BookRepository bookRepository;

    @Bean
    BookUseCases getBookUseCases()
    {
        return new BookService(bookRepository);
    }
}
