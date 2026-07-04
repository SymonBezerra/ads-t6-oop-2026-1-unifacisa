package org.unifacisa.turma6.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.unifacisa.turma6.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
}
