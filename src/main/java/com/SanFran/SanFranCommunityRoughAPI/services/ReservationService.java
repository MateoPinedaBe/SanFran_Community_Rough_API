package com.SanFran.SanFranCommunityRoughAPI.services;

import com.SanFran.SanFranCommunityRoughAPI.models.User;
import com.SanFran.SanFranCommunityRoughAPI.repositories.IReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ReservationService {

    // Inject Dependencies from the Reservation Repository

    @Autowired
    private IReservationRepository reservationRepository;

    public boolean saveReservationInBd(User data) {
        // Validate Received Data with Business logic
        // Save data in bd accompanied by the repository
        return false;
    }

    public boolean changeReservationInBd(User newData, UUID id) {
        // Validate Received Data with Business logic
        // Modify data in bd accompanied by the repository
        return false;
    }

    public boolean deleteReservationFromBd(UUID id) {
        // Search and validate ID in bd
        // delete register in bd
        return false;
    }

    public boolean findReservationInBdById(UUID id) {
        // Search and validate ID in bd
        // Return register from bd
        return false;
    }

    public boolean findReservationInBdByName(String name) {
        // Search and validate Name in bd
        // Return register from bd
        return false;
    }
}
