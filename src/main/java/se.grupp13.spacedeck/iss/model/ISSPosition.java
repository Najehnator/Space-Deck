package se.grupp13.spacedeck.iss.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ISSPosition(String name, int id, Double latitude, Double longitude, Double altitude, Double velocity, String visibility, Double footprint, long timestamp) {

}
