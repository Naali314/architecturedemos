package com.example.architecturedemos.adapter.out.persistence.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "author")
@Getter
@Setter
public class AuthorEntity extends AuditedBaseEntity
{
    @Column(unique = true, nullable = false)
    // man könnte es auch an der Klasse angeben und einen Namen mitgeben, solange es nur ein UK
    // ist, finde ich das so aber besser - trotz autogeneriertem UK-Namen
    private String name;

//    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, orphanRemoval = true)
//    // alle Operationen auf einen Autor werden an seine Bücher propagiert
//    private List<BookEntity> books;
}
