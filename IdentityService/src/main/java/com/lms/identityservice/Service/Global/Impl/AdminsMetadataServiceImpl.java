package com.lms.identityservice.Service.Global.Impl;

import com.LMS.DTOs.AdminsDTO.AdminMetadataDTO;
import com.lms.identityservice.Repository.Global.AdminMetadataRepository;
import com.lms.identityservice.Service.Global.AdminMetadataService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AdminsMetadataServiceImpl implements AdminMetadataService {

    private final AdminMetadataRepository  adminMetadataRepository;


    @Override
    public AdminMetadataDTO addAdmin(AdminMetadataDTO adminDTO) {
        return null;
    }

    @Override
    public void removeAdmin(UUID userId) {

    }

    @Override
    public AdminMetadataDTO updateAdmin(AdminMetadataDTO adminDTO) {
        return null;
    }
}
