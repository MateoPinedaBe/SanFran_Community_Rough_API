package com.SanFran.SanFranCommunityRoughAPI.services;

import com.SanFran.SanFranCommunityRoughAPI.models.Reservation;
import com.SanFran.SanFranCommunityRoughAPI.repositories.IReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class ReservationService {

    // Inject Dependencies from the Reservation Repository

    @Autowired
    private IReservationRepository reservationRepository;

    public Reservation saveReservationInBd(Reservation data) {
        // Validate Received Data with Business logic
        if (data == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Reservation data must not be null.");

        if (data.getDate() == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Date is required.");
        if (data.getDate().isBefore(LocalDate.now()))
            throw new ResponseStatusException(HttpStatus.valueOf(422), "Date must not be in the past.");

        if (data.getStartTime() == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Start time is required.");
        if (data.getEndTime() == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "End time is required.");
        if (!data.getEndTime().isAfter(data.getStartTime()))
            throw new ResponseStatusException(HttpStatus.valueOf(422), "End time must be after start time.");

        // Save data in bd accompanied by the repository
        return reservationRepository.save(data);
    }

    public Reservation changeReservationInBd(Reservation newData, UUID id) {
        // Validate Received Data with Business logic
        if (newData == null || id == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Reservation data and ID must not be null.");

        if (newData.getDate() == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Date is required.");
        if (newData.getDate().isBefore(LocalDate.now()))
            throw new ResponseStatusException(HttpStatus.valueOf(422), "Date must not be in the past.");

        if (newData.getStartTime() == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Start time is required.");
        if (newData.getEndTime() == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "End time is required.");
        if (!newData.getEndTime().isAfter(newData.getStartTime()))
            throw new ResponseStatusException(HttpStatus.valueOf(422), "End time must be after start time.");

        // Modify data in bd accompanied by the repository
        Reservation existing = reservationRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "The Reservation was not found in the database."));

        existing.setDate(newData.getDate());
        existing.setStartTime(newData.getStartTime());
        existing.setEndTime(newData.getEndTime());
        return reservationRepository.save(existing);
    }

    public ResponseEntity<String> deleteReservationFromBd(UUID id) {
        // Search and validate ID in bd
        if (id == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID must not be null.");
        if (!reservationRepository.existsById(id))
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "The Reservation was not found in the database.");

        // delete register in bd
        reservationRepository.deleteById(id);
        return ResponseEntity.ok("Reservation deleted successfully.");
    }

    public Reservation findReservationInBdById(UUID id) {
        // Search and validate ID in bd
        if (id == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID must not be null.");

        // Return register from bd
        return reservationRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "The Reservation was not found in the database."));
    }

    public List<Reservation> findAllReservationsInBd() {
        return reservationRepository.findAll();
    }

    public List<Reservation> findReservationInBdByDate(LocalDate date) {
        // Search and validate Date in bd
        if (date == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Date must not be null.");

        // Return register from bd
        return reservationRepository.findByDate(date);
    }
}
