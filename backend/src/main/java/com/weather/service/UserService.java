package com.weather.service;

import com.weather.entity.User;
import com.weather.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Set;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
    }

    @Transactional
    public Set<String> addFavoriteLocation(String username, String city) {
        User user = getUserByUsername(username);
        user.getFavoriteLocations().add(city);
        userRepository.save(user);
        return user.getFavoriteLocations();
    }

    @Transactional
    public Set<String> removeFavoriteLocation(String username, String city) {
        User user = getUserByUsername(username);
        user.getFavoriteLocations().remove(city);
        userRepository.save(user);
        return user.getFavoriteLocations();
    }

    public Set<String> getFavoriteLocations(String username) {
        return getUserByUsername(username).getFavoriteLocations();
    }
}
