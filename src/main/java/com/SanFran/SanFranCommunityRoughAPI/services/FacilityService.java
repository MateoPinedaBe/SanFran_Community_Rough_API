package com.SanFran.SanFranCommunityRoughAPI.services;

import com.SanFran.SanFranCommunityRoughAPI.models.User;
import com.SanFran.SanFranCommunityRoughAPI.repositories.IFacilityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class FacilityService {

    // Inject Dependencies from the Facility Repository

    @Autowired
    private IFacilityRepository facilityRepository;

    public boolean saveFacilityInBd(User data) {
        // Validate Received Data with Business logic
        // Save data in bd accompanied by the repository
        return false;
    }

    public boolean changeFacilityInBd(User newData, UUID id) {
        // Validate Received Data with Business logic
        // Modify data in bd accompanied by the repository
        return false;
    }

    public boolean deleteFacilityFromBd(UUID id) {
        // Search and validate ID in bd
        // delete register in bd
        return false;
    }

    public boolean findFacilityInBdById(UUID id) {
        // Search and validate ID in bd
        // Return register from bd
        return false;
    }

    public boolean findFacilityInBdByName(String name) {
        // Search and validate Name in bd
        // Return register from bd
        return false;
    }
}
