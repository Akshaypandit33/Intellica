package com.lms.identityservice.Repository.Global;

import com.lms.identityservice.Model.Global.AdminsMetadata;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AdminMetadataRepository extends JpaRepository<AdminsMetadata, UUID> {
}
