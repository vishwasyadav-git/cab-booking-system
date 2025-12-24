package com.cabbookingapplication.controllers;

import com.cabbookingapplication.DTOs.DriverRequest;
import com.cabbookingapplication.models.Driver;
import com.cabbookingapplication.models.Location;
import com.cabbookingapplication.models.Vehicle;
import com.cabbookingapplication.services.DriverService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/drivers")
public class DriverController {

    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    @PostMapping
    public String addDriver(@RequestBody @Valid DriverRequest req) {
        Driver driver = new Driver(
                req.name(),
                req.gender(),
                req.age(),
                new Vehicle(req.vehicleModel(), req.vehicleNumber()),
                new Location(req.x(), req.y())
        );
        driverService.addDriver(driver);
        return "Driver onboarded";
    }
}
