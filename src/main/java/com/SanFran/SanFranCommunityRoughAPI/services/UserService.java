package com.SanFran.SanFranCommunityRoughAPI.services;

import com.SanFran.SanFranCommunityRoughAPI.models.User;
import com.SanFran.SanFranCommunityRoughAPI.repositories.IUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;

@Service
public class UserService {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private static final String[] VALID_ROLES = {"ADMIN", "RESIDENT", "STAFF"};
    private static final String[] VALID_SUB_ROLES = {"OWNER", "TENANT", "GUEST"};

    // Inject Dependencies from the User Repository

    @Autowired
    private IUserRepository userRepository;

    public User saveUserInBd(User data) {
        // Validate Received Data with Business logic
        if (data == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "User data must not be null.");

        if (data.getNames() == null || data.getNames().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name is required.");
        if (data.getNames().length() < 2 || data.getNames().length() > 100)
            throw new ResponseStatusException(HttpStatus.valueOf(422), "Name must be between 2 and 100 characters.");

        if (data.getIdDocument() == null || data.getIdDocument().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID document is required.");
        if (!data.getIdDocument().matches("[A-Za-z0-9]{5,20}"))
            throw new ResponseStatusException(HttpStatus.valueOf(422), "ID document must be alphanumeric between 5 and 20 characters.");

        if (data.getEmail() == null || data.getEmail().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email is required.");
        if (!EMAIL_PATTERN.matcher(data.getEmail()).matches())
            throw new ResponseStatusException(HttpStatus.valueOf(422), "Email format is invalid.");

        if (data.getPassword() == null || data.getPassword().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Password is required.");
        if (data.getPassword().length() < 8)
            throw new ResponseStatusException(HttpStatus.valueOf(422), "Password must be at least 8 characters long.");

        if (data.getRole() == null || data.getRole().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Role is required.");
        if (!isValidRole(data.getRole()))
            throw new ResponseStatusException(HttpStatus.valueOf(422), "Role must be one of: ADMIN, RESIDENT, STAFF.");

        if (data.getSubRole() == null || data.getSubRole().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Sub-role is required.");
        if (!isValidSubRole(data.getSubRole()))
            throw new ResponseStatusException(HttpStatus.valueOf(422), "Sub-role must be one of: OWNER, TENANT, GUEST.");

        // Save data in bd accompanied by the repository
        return userRepository.save(data);
    }

    public User changeUserInBd(User newData, UUID id) {
        // Validate Received Data with Business logic
        if (newData == null || id == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "User data and ID must not be null.");

        if (newData.getNames() == null || newData.getNames().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name is required.");
        if (newData.getNames().length() < 2 || newData.getNames().length() > 100)
            throw new ResponseStatusException(HttpStatus.valueOf(422), "Name must be between 2 and 100 characters.");

        if (newData.getIdDocument() == null || newData.getIdDocument().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID document is required.");
        if (!newData.getIdDocument().matches("[A-Za-z0-9]{5,20}"))
            throw new ResponseStatusException(HttpStatus.valueOf(422), "ID document must be alphanumeric between 5 and 20 characters.");

        if (newData.getEmail() == null || newData.getEmail().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email is required.");
        if (!EMAIL_PATTERN.matcher(newData.getEmail()).matches())
            throw new ResponseStatusException(HttpStatus.valueOf(422), "Email format is invalid.");

        if (newData.getPassword() == null || newData.getPassword().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Password is required.");
        if (newData.getPassword().length() < 8)
            throw new ResponseStatusException(HttpStatus.valueOf(422), "Password must be at least 8 characters long.");

        if (newData.getRole() == null || newData.getRole().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Role is required.");
        if (!isValidRole(newData.getRole()))
            throw new ResponseStatusException(HttpStatus.valueOf(422), "Role must be one of: ADMIN, RESIDENT, STAFF.");

        if (newData.getSubRole() == null || newData.getSubRole().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Sub-role is required.");
        if (!isValidSubRole(newData.getSubRole()))
            throw new ResponseStatusException(HttpStatus.valueOf(422), "Sub-role must be one of: OWNER, TENANT, GUEST.");

        // Modify data in bd accompanied by the repository
        User existing = userRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "The User was not found in the database."));

        existing.setNames(newData.getNames());
        existing.setIdDocument(newData.getIdDocument());
        existing.setEmail(newData.getEmail());
        existing.setPassword(newData.getPassword());
        existing.setRole(newData.getRole());
        existing.setSubRole(newData.getSubRole());
        return userRepository.save(existing);
    }

    public ResponseEntity<String> deleteUserFromBd(UUID id) {
        // Search and validate ID in bd
        if (id == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID must not be null.");
        if (!userRepository.existsById(id))
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "The User was not found in the database.");

        // delete register in bd
        userRepository.deleteById(id);
        return ResponseEntity.ok("User deleted successfully.");
    }

    public User findUserInBdById(UUID id) {
        // Search and validate ID in bd
        if (id == null)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID must not be null.");

        // Return register from bd
        return userRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "The User was not found in the database."));
    }

    public List<User> findAllUsersInBd() {
        return userRepository.findAll();
    }

    public List<User> findUsersInBdByNames(String names) {
        // Search and validate Name in bd
        if (names == null || names.isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name must not be blank.");

        // Return register from bd
        return userRepository.findByNamesContainingIgnoreCase(names);
    }

    // ── helpers ──────────────────────────────────────────────────────────────

    private boolean isValidRole(String role) {
        for (String valid : VALID_ROLES) {
            if (valid.equalsIgnoreCase(role)) return true;
        }
        return false;
    }

    private boolean isValidSubRole(String subRole) {
        for (String valid : VALID_SUB_ROLES) {
            if (valid.equalsIgnoreCase(subRole)) return true;
        }
        return false;
    }
}
