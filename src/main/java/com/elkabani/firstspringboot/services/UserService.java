package com.elkabani.firstspringboot.services;

import com.elkabani.firstspringboot.entities.Address;
import com.elkabani.firstspringboot.entities.User;
import com.elkabani.firstspringboot.repositories.ProfileRepository;
import com.elkabani.firstspringboot.repositories.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final EntityManager entityManager;
    private final ProfileRepository profileRepository;

    @Transactional
    public void showEntityState()
    {
        var user = User.builder()
                .name("James Mark")
                .email("jmark@email.com")
                .password("james123")
                .build();
        if(entityManager.contains(user))
        {
            System.out.println("Persistent");
        }
        else
        {
            System.out.println("Transient / Detached");
        }

        userRepository.save(user);

        if(entityManager.contains(user))
        {
            System.out.println("Persistent");
        }
        else
        {
            System.out.println("Transient / Detached");
        }
    }

    @Transactional
    public void showRelatedEntities() {
        var optionalProfile = profileRepository.findById(3L);

        if (optionalProfile.isPresent()) {
            var profile = optionalProfile.get();
            System.out.println("Profile found for user: " + profile.getUser().getEmail());
        } else {
            System.out.println("Profile with ID 3 not found in the database.");
        }
    }


    public void persistRelated()
    {
        var user = User.builder()
                .name("Alice Johnson")
                .email("ajohnson@email.com")
                .password("alicepwd")
                .build();
        var address = Address.builder()
                .street("456 Elm St")
                .city("Metropolis")
                .state("NY")
                .zipCode("10001")
                .build();
        var address1 = Address.builder()
                .street("789 Oak St")
                .city("Metropolis")
                .state("NY")
                .zipCode("10002")
                .build();
        user.addAddress(address);
        user.addAddress(address1);
        userRepository.save(user);
    }
    @Transactional
    public void deleteRelated() {
        var userOptional = userRepository.findById(11L);
        if (userOptional.isEmpty()) {
            System.out.println("No user found with ID 11");
            return;
        }

        var user = userOptional.get();

        if (user.getAddresses().isEmpty()) {
            System.out.println("No addresses found for user " + user.getName());
            return;
        }

        var address = user.getAddresses().getFirst();
        user.removeAddress(address);
        userRepository.save(user);

        System.out.println("Address removed successfully for user " + user.getName());
    }

}
