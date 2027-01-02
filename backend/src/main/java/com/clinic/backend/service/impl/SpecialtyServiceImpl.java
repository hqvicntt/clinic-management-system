package com.clinic.backend.service.impl;

import com.clinic.backend.dto.specialty.SpecialtyRequest;
import com.clinic.backend.dto.specialty.SpecialtyResponse;
import com.clinic.backend.entity.Specialty;
import com.clinic.backend.exception.ConflictException;
import com.clinic.backend.exception.ResourceNotFoundException;
import com.clinic.backend.repository.SpecialtyRepository;
import com.clinic.backend.service.SpecialtyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SpecialtyServiceImpl implements SpecialtyService {

    private final SpecialtyRepository specialtyRepository;

    @Override
    @Transactional(readOnly = true) // Optimizes performance for read-only database queries
    public List<SpecialtyResponse> getAllSpecialties() {
        return specialtyRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public SpecialtyResponse getSpecialtyById(Long id) {
        Specialty specialty = specialtyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Specialty not found with id: " + id));
        return mapToResponse(specialty);
    }

    @Override
    @Transactional
    public SpecialtyResponse createSpecialty(SpecialtyRequest request) {
        // Prevent duplicate specialty name
        if(specialtyRepository.existsByNameIgnoreCase(request.getName().trim())) {
            throw new ConflictException("Specialty already exists with name: " + request.getName());
        }

        Specialty specialty = Specialty.builder()
                .name(request.getName().trim())
                .description(request.getDescription())
                .iconUrl(request.getIconUrl())
                .build();

        return mapToResponse(specialtyRepository.save(specialty));
    }

    @Override
    @Transactional
    public SpecialtyResponse updateSpecialty(Long id, SpecialtyRequest request) {
        Specialty specialty = specialtyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Specialty not found with id: " + id));

        String newName = request.getName().trim();
        // Check duplicate name only if the user changed the specialty name
        if(!specialty.getName().equalsIgnoreCase(newName) && specialtyRepository.existsByNameIgnoreCase(newName)) {
            throw new ConflictException("Specialty already exists with name: " + newName);
        }

        specialty.setName(newName);
        specialty.setDescription(request.getDescription());
        specialty.setIconUrl(request.getIconUrl());

        return mapToResponse(specialtyRepository.save(specialty));
    }

    @Override
    @Transactional
    public void deleteSpecialty(Long id) {
        if(!specialtyRepository.existsById(id)) {
            throw new ResourceNotFoundException("Specialty not found with id: " + id);
        }
        specialtyRepository.deleteById(id);
    }

    // Helper method to convert Entity into DTO Response
    private SpecialtyResponse mapToResponse(Specialty specialty) {
        return SpecialtyResponse.builder()
                .id(specialty.getId())
                .name(specialty.getName())
                .description(specialty.getDescription())
                .iconUrl(specialty.getIconUrl())
                .build();
    }
}
