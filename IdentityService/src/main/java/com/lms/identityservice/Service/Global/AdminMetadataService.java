package com.lms.identityservice.Service.Global;


import com.LMS.DTOs.AdminsDTO.AdminMetadataDTO;

import java.util.UUID;

public interface AdminMetadataService {
    AdminMetadataDTO addAdmin(AdminMetadataDTO adminDTO);
    void removeAdmin(UUID userId);
    AdminMetadataDTO updateAdmin(AdminMetadataDTO adminDTO);

}
