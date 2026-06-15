package com.weather.controller;

import com.weather.dto.*;
import com.weather.entity.WeatherAlert;
import com.weather.service.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired private UserService userService;
    @Autowired private AlertService alertService;

    // ── Favorites ──────────────────────────────────────────────────────────────

    @GetMapping("/favorites")
    public ResponseEntity<ApiResponse<Set<String>>> getFavorites(
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(ApiResponse.success(
                userService.getFavoriteLocations(userDetails.getUsername())));
    }

    @PostMapping("/favorites/{city}")
    public ResponseEntity<ApiResponse<Set<String>>> addFavorite(
            @PathVariable String city,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(ApiResponse.success(
                "City added to favorites",
                userService.addFavoriteLocation(userDetails.getUsername(), city)));
    }

    @DeleteMapping("/favorites/{city}")
    public ResponseEntity<ApiResponse<Set<String>>> removeFavorite(
            @PathVariable String city,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(ApiResponse.success(
                "City removed from favorites",
                userService.removeFavoriteLocation(userDetails.getUsername(), city)));
    }

    // ── Alerts ─────────────────────────────────────────────────────────────────

    @GetMapping("/alerts")
    public ResponseEntity<ApiResponse<List<WeatherAlert>>> getAlerts(
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(ApiResponse.success(
                alertService.getUserAlerts(userDetails.getUsername())));
    }

    @PostMapping("/alerts")
    public ResponseEntity<ApiResponse<WeatherAlert>> createAlert(
            @Valid @RequestBody AlertRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(ApiResponse.success(
                "Alert created",
                alertService.createAlert(userDetails.getUsername(), request)));
    }

    @DeleteMapping("/alerts/{id}")
    public ResponseEntity<ApiResponse<String>> deleteAlert(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {
        alertService.deleteAlert(id, userDetails.getUsername());
        return ResponseEntity.ok(ApiResponse.success("Alert deleted", null));
    }
}
