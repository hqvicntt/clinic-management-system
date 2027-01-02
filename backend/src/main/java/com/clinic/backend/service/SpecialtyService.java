package com.clinic.backend.service;

import com.clinic.backend.dto.specialty.SpecialtyRequest;
import com.clinic.backend.dto.specialty.SpecialtyResponse;

import java.util.List;

public interface SpecialtyService {
    List<SpecialtyResponse> getAllSpecialties();
    SpecialtyResponse getSpecialtyById(Long id);
    SpecialtyResponse createSpecialty(SpecialtyRequest request);
    SpecialtyResponse updateSpecialty(Long id, SpecialtyRequest request);
    void deleteSpecialty(Long id);
}
