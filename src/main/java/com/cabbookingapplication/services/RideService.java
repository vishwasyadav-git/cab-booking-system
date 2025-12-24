package com.cabbookingapplication.services;

import com.cabbookingapplication.exceptions.DriverNotFoundException;
import com.cabbookingapplication.exceptions.UserNotFoundException;
import com.cabbookingapplication.models.Driver;
import com.cabbookingapplication.models.Location;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class RideService {

    private static final double MAX_DISTANCE = 5.0;

    private final UserService userService;
    private final DriverService driverService;

    public RideService(UserService userService, DriverService driverService) {
        this.userService = userService;
        this.driverService = driverService;
    }

    public List<String> findRide(String username, Location source) throws UserNotFoundException {
        userService.getUser(username);

        return driverService.getAvailableDrivers()
                .stream()
                .filter(d -> d.getCurrentLocation().distanceTo(source) <= MAX_DISTANCE)
                .sorted(Comparator.comparingDouble(
                        d -> d.getCurrentLocation().distanceTo(source)))
                .map(Driver::getName)
                .toList();
    }

    public void chooseRide(String username, String driverName) throws UserNotFoundException, DriverNotFoundException {
        userService.getUser(username);
        Driver driver = driverService.getDriver(driverName);

        if (!driver.isAvailable()) {
            throw new IllegalStateException("Driver not available");
        }
        driver.markUnavailable();
    }
}
