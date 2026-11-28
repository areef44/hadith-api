package com.domain.models.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.domain.models.entities.AppUser;
import java.util.Optional;


public interface AppUserRepo extends JpaRepository<AppUser, Long> {
    
    Optional<AppUser> findByEmail(String email);

}
