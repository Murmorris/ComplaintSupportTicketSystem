package com.example.ComplainSupportTicket.service;

import com.example.ComplainSupportTicket.model.Location;
import java.util.List;
import java.util.Optional;

public interface LocationService {
    Location createLocation(Location location);

    List<Location> getAllLocations();

    Optional<Location> getLocationById(Long id);

    List<Location> getLocationsByProvince(Long provinceId);

    void deleteLocation(Long id);
}
