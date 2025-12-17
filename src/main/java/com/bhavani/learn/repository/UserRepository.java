package com.bhavani.learn.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.bhavani.learn.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {//(all the custom method we used should be declared in the UserTRepository)
    Optional<User> findById(Long id);
}
