package com.example.architecturedemos.adapter.out.persistence.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookEntityJpaRepository extends JpaRepository<BookEntity, Long>
{
    List<BookEntity> findByAuthorId(Long authorId);
}
