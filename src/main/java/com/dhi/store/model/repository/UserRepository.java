package com.dhi.store.model.repository;

import com.dhi.store.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    //Create custom query with param
    User findByMail(String mail);

}
