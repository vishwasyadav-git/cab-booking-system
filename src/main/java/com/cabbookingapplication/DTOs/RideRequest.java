package com.cabbookingapplication.DTOs;

public record RideRequest(
        String username,
        int sourceX,
        int sourceY,
        int destX,
        int destY
) {}
