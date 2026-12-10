package se.grupp13.spacedeck.iss.model;

public record IssPosition(
        double latitude,
        double longitude,
        double altitude,
        double velocity,
        long timestamp
) {}