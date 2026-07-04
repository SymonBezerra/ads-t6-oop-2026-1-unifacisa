package org.unifacisa.turma6.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.unifacisa.turma6.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
