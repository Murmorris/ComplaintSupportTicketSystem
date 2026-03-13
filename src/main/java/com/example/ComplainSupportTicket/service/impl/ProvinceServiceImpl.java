package com.example.ComplainSupportTicket.service.impl;

import com.example.ComplainSupportTicket.model.Province;
import com.example.ComplainSupportTicket.repository.ProvinceRepository;
import com.example.ComplainSupportTicket.service.ProvinceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProvinceServiceImpl implements ProvinceService {
    private final ProvinceRepository provinceRepository;

    @Override
    public Province createProvince(Province province) {
        return provinceRepository.save(province);
    }

    @Override
    public List<Province> getAllProvinces() {
        return provinceRepository.findAll();
    }

    @Override
    public Optional<Province> getProvinceById(Long id) {
        return provinceRepository.findById(id);
    }

    @Override
    public void deleteProvince(Long id) {
        provinceRepository.deleteById(id);
    }
}
