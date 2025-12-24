package com.cabbookingapplication.services;

import com.cabbookingapplication.exceptions.DriverNotFoundException;
import com.cabbookingapplication.models.Driver;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
public class DriverService {

    private final Map<String, Driver> drivers = new ConcurrentHashMap<>();

    public void addDriver(Driver driver) {
        drivers.put(driver.getName(), driver);
    }

    public List<Driver> getAvailableDrivers() {
        return drivers.values()
                .stream()
                .filter(Driver::isAvailable)
                .collect(Collectors.toList());
    }

    public Driver getDriver(String name) throws DriverNotFoundException {
        Driver driver = drivers.get(name);
        if (driver == null) {
            throw new DriverNotFoundException("Driver not found: " + name);
        }
        return driver;
    }
}
