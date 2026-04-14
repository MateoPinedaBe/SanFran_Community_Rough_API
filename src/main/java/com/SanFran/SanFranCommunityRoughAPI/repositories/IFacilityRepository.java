package com.SanFran.SanFranCommunityRoughAPI.repositories;

import com.SanFran.SanFranCommunityRoughAPI.models.Facility;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface IFacilityRepository extends JpaRepository<Facility, UUID> {
    List<Facility> findByNameContainingIgnoreCase(String name);
}
