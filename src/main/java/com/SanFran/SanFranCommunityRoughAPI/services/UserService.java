package com.SanFran.SanFranCommunityRoughAPI.services;

import com.SanFran.SanFranCommunityRoughAPI.models.User;
import com.SanFran.SanFranCommunityRoughAPI.repositories.IUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {

    // Inject Dependencies from the User Repository

    @Autowired
    private IUserRepository userRepository;

    public boolean saveUserInBd(User data) {
        // Validate Received Data with Business logic
        // Save data in bd accompanied by the repository
        return false;
    }

    public boolean changeUserInBd(User newData, UUID id) {
        // Validate Received Data with Business logic
        // Modify data in bd accompanied by the repository
        return false;
    }

    public boolean deleteUserFromBd(UUID id) {
        // Search and validate ID in bd
        // delete register in bd
        return false;
    }

    public boolean findUserInBdById(UUID id) {
        // Search and validate ID in bd
        // Return register from bd
        return false;
    }

    public boolean findUsersInBdByNames(String names) {
        // Search and validate Name in bd
        // Return register from bd
        return false;
    }
}
