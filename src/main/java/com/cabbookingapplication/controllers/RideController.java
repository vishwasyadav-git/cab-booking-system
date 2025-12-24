package com.cabbookingapplication.controllers;

import com.cabbookingapplication.DTOs.RideRequest;
import com.cabbookingapplication.exceptions.DriverNotFoundException;
import com.cabbookingapplication.exceptions.UserNotFoundException;
import com.cabbookingapplication.models.Location;
import com.cabbookingapplication.services.RideService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/rides")
public class RideController {

    private final RideService rideService;

    public RideController(RideService rideService) {
        this.rideService = rideService;
    }

    @PostMapping("/find")
    public List<String> findRide(@RequestBody RideRequest req) throws UserNotFoundException {
        List<String> rides = rideService.findRide(
                req.username(),
                new Location(req.sourceX(), req.sourceY())
        );

        if (rides.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "No ride found");
        }
        return rides;
    }

    @PostMapping("/choose")
    public String chooseRide(String username, String driverName) throws UserNotFoundException, DriverNotFoundException {
        rideService.chooseRide(username, driverName);
        return "Ride booked successfully";
    }
}

