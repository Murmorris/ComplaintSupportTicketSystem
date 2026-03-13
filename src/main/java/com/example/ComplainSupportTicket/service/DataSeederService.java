package com.example.ComplainSupportTicket.service;

import com.example.ComplainSupportTicket.dto.LocationDTO;
import com.example.ComplainSupportTicket.model.*;
import com.example.ComplainSupportTicket.repository.*;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class DataSeederService {

    private final ProvinceRepository provinceRepository;
    private final DistrictRepository districtRepository;
    private final SectorRepository sectorRepository;
    private final CellRepository cellRepository;
    private final VillageRepository villageRepository;
    private final ObjectMapper objectMapper;

    private static final String LOCATIONS_URL = "https://raw.githubusercontent.com/jnkindi/rwanda-locations-json/master/locations.json";

    @Transactional
    public void seedData() {
        if (provinceRepository.count() > 0) {
            log.info("Administrative data already seeded.");
            return;
        }

        try {
            log.info("Fetching administrative data from {}", LOCATIONS_URL);
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(LOCATIONS_URL))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            List<LocationDTO> locations = objectMapper.readValue(response.body(),
                    new TypeReference<List<LocationDTO>>() {
                    });

            log.info("Seeding {} location entries...", locations.size());

            for (LocationDTO dto : locations) {
                Province province = provinceRepository.findByCode(dto.getProvinceCode())
                        .orElseGet(() -> provinceRepository.save(Province.builder()
                                .name(dto.getProvinceName())
                                .code(dto.getProvinceCode())
                                .build()));

                District district = districtRepository.findByCode(dto.getDistrictCode())
                        .orElseGet(() -> districtRepository.save(District.builder()
                                .name(dto.getDistrictName())
                                .code(dto.getDistrictCode())
                                .province(province)
                                .build()));

                Sector sector = sectorRepository.findByCode(dto.getSectorCode())
                        .orElseGet(() -> sectorRepository.save(Sector.builder()
                                .name(dto.getSectorName())
                                .code(dto.getSectorCode())
                                .district(district)
                                .build()));

                Cell cell = cellRepository.findByCode(dto.getCellCode())
                        .orElseGet(() -> cellRepository.save(Cell.builder()
                                .name(dto.getCellName())
                                .code(dto.getCellCode())
                                .sector(sector)
                                .build()));

                villageRepository.findByCode(dto.getVillageCode())
                        .orElseGet(() -> villageRepository.save(Village.builder()
                                .name(dto.getVillageName())
                                .code(dto.getVillageCode())
                                .cell(cell)
                                .build()));
            }

            log.info("Administrative data seeding completed.");
        } catch (Exception e) {
            log.error("Error seeding administrative data", e);
        }
    }
}
