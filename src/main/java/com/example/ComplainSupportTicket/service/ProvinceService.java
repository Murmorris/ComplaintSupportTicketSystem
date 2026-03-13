package com.example.ComplainSupportTicket.service;

import com.example.ComplainSupportTicket.model.Province;
import java.util.List;
import java.util.Optional;

public interface ProvinceService {
    Province createProvince(Province province);

    List<Province> getAllProvinces();

    Optional<Province> getProvinceById(Long id);

    void deleteProvince(Long id);
}
