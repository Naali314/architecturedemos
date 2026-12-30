package com.example.architecturedemos.adapter.out.persistence.jpa;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "book")
public class BookEntity extends AuditedBaseEntity
{
    private String title;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id") /* mit der Annotation steuert man den spezifisch gewünschten Namen der entstehenden Spalte für den FK */
    private AuthorEntity author;
}
