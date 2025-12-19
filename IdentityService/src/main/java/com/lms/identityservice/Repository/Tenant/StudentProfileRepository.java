package com.lms.identityservice.Repository.Tenant;

import com.lms.identityservice.Model.Tenant.StudentProfile;
import org.springframework.data.domain.Limit;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface StudentProfileRepository extends JpaRepository<StudentProfile, UUID> {

    @Query("SELECT s FROM StudentProfile s " +
            "WHERE LOWER(s.email) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
            "LOWER(s.phoneNumber) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
            "LOWER(s.enrollmentNumber) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
            "LOWER(s.studentId) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<StudentProfile> searchStudentsByQuery(
            @Param("query") String query // ✅ Only one parameter required now
    );

    Optional<StudentProfile> findByStudentIdIgnoreCase(String studentId);

    Optional<StudentProfile> findByEmailIgnoreCase(String email);
}
