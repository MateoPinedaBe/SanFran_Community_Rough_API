package com.SanFran.SanFranCommunityRoughAPI.repositories;

import com.SanFran.SanFranCommunityRoughAPI.models.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface IReservationRepository extends JpaRepository<Reservation, UUID> {
}
