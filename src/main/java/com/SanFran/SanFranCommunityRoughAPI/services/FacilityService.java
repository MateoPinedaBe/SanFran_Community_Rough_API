package com.SanFran.SanFranCommunityRoughAPI.services;

import com.SanFran.SanFranCommunityRoughAPI.models.Facility;
import com.SanFran.SanFranCommunityRoughAPI.repositories.IFacilityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class FacilityService {

    // Inject Dependencies from the Facility Repository

    @Autowired
    private IFacilityRepository facilityRepository;

    public Facility saveFacilityInBd(Facility data) {
        // Validate Received Data with Business logic
        if (data == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Facility data must not be null.");

        if (data.getName() == null || data.getName().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name is required.");
        if (data.getName().length() < 2 || data.getName().length() > 100)
            throw new ResponseStatusException(HttpStatus.valueOf(422), "Name must be between 2 and 100 characters.");

        if (data.getDescription() == null || data.getDescription().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Description is required.");
        if (data.getDescription().length() > 500)
            throw new ResponseStatusException(HttpStatus.valueOf(422), "Description must not exceed 500 characters.");

        if (data.getImageUrl() == null || data.getImageUrl().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Image URL is required.");
        if (!data.getImageUrl().matches("https?://.+"))
            throw new ResponseStatusException(HttpStatus.valueOf(422), "Image URL must start with http:// or https://.");

        if (data.getCapacity() == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Capacity is required.");
        if (data.getCapacity() < 1 || data.getCapacity() > 10000)
            throw new ResponseStatusException(HttpStatus.valueOf(422), "Capacity must be between 1 and 10000.");

        // Save data in bd accompanied by the repository
        return facilityRepository.save(data);
    }

    public Facility changeFacilityInBd(Facility newData, UUID id) {
        // Validate Received Data with Business logic
        if (newData == null || id == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Facility data and ID must not be null.");

        if (newData.getName() == null || newData.getName().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name is required.");
        if (newData.getName().length() < 2 || newData.getName().length() > 100)
            throw new ResponseStatusException(HttpStatus.valueOf(422), "Name must be between 2 and 100 characters.");

        if (newData.getDescription() == null || newData.getDescription().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Description is required.");
        if (newData.getDescription().length() > 500)
            throw new ResponseStatusException(HttpStatus.valueOf(422), "Description must not exceed 500 characters.");

        if (newData.getImageUrl() == null || newData.getImageUrl().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Image URL is required.");
        if (!newData.getImageUrl().matches("https?://.+"))
            throw new ResponseStatusException(HttpStatus.valueOf(422), "Image URL must start with http:// or https://.");

        if (newData.getCapacity() == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Capacity is required.");
        if (newData.getCapacity() < 1 || newData.getCapacity() > 10000)
            throw new ResponseStatusException(HttpStatus.valueOf(422), "Capacity must be between 1 and 10000.");

        // Modify data in bd accompanied by the repository
        Facility existing = facilityRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "The Facility was not found in the database."));

        existing.setName(newData.getName());
        existing.setDescription(newData.getDescription());
        existing.setImageUrl(newData.getImageUrl());
        existing.setCapacity(newData.getCapacity());
        return facilityRepository.save(existing);
    }

    public ResponseEntity<String> deleteFacilityFromBd(UUID id) {
        // Search and validate ID in bd
        if (id == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID must not be null.");
        if (!facilityRepository.existsById(id))
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "The Facility was not found in the database.");

        // delete register in bd
        facilityRepository.deleteById(id);
        return ResponseEntity.ok("Facility deleted successfully.");
    }

    public Facility findFacilityInBdById(UUID id) {
        // Search and validate ID in bd
        if (id == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID must not be null.");

        // Return register from bd
        return facilityRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "The Facility was not found in the database."));
    }

    public List<Facility> findAllFacilitiesInBd() {
        return facilityRepository.findAll();
    }

    public List<Facility> findFacilityInBdByName(String name) {
        // Search and validate Name in bd
        if (name == null || name.isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name must not be blank.");

        // Return register from bd
        return facilityRepository.findByNameContainingIgnoreCase(name);
    }
}
