package com.SanFran.SanFranCommunityRoughAPI.repositories;

import com.SanFran.SanFranCommunityRoughAPI.models.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface IReservationRepository extends JpaRepository<Reservation, UUID> {
    List<Reservation> findByDate(LocalDate date);
}
