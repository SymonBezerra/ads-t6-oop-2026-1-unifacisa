package org.unifacisa.turma6.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.unifacisa.turma6.entity.UserBook;

import java.util.List;

public interface UserBookRepository extends JpaRepository<UserBook, Long> {
    long countByUserId(Long userId);

    List<UserBook> findAllByOrderByCreatedAtDesc();
}
