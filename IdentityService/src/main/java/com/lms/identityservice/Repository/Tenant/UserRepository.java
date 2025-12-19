package com.lms.identityservice.Repository.Tenant;

import com.LMS.DTOs.UserService.UserResponseDTO;
import com.lms.identityservice.Model.Tenant.Users;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<Users, UUID> {
    Optional<Users> findByEmailIgnoreCase(String email);

    Page<Users> findAllUsers(Pageable pageable);

    Boolean existsUsersByEmailIgnoreCase(String email);

    @Query("""
    SELECT DISTINCT u
    FROM Users u
    WHERE
        LOWER(u.firstName) LIKE LOWER(CONCAT('%', :q, '%'))
     OR LOWER(u.lastName) LIKE LOWER(CONCAT('%', :q, '%'))
     OR LOWER(u.email) LIKE LOWER(CONCAT('%', :q, '%'))
     OR u.phoneNumber LIKE CONCAT('%', :q, '%')
   """)
    Page<Users> searchUsers(@Param("q") String q, Pageable pageable);

    Boolean existsUsersByIdIs(UUID id);
}
