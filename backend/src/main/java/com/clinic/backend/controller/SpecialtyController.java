package com.clinic.backend.controller;

import com.clinic.backend.common.ApiResponse;
import com.clinic.backend.dto.specialty.SpecialtyRequest;
import com.clinic.backend.dto.specialty.SpecialtyResponse;
import com.clinic.backend.service.SpecialtyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/specialties") // Base URL following RESTful API versioning standard
@RequiredArgsConstructor
public class SpecialtyController {

    private final SpecialtyService specialtyService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<SpecialtyResponse>>> getAllSpecialties() {
        List<SpecialtyResponse> specialties = specialtyService.getAllSpecialties();
        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK.value(), "Fetched specialties successfully", specialties));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SpecialtyResponse>> getSpecialtyById(@PathVariable Long id) {
        SpecialtyResponse specialty = specialtyService.getSpecialtyById(id);
        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK.value(), "Fetched specialty details successfully", specialty));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SpecialtyResponse>> createSpecialty(@Valid @RequestBody SpecialtyRequest request) {
        SpecialtyResponse created = specialtyService.createSpecialty(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(HttpStatus.CREATED.value(), "Created specialty successfully", created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<SpecialtyResponse>> updateSpecialty(
            @PathVariable Long id,
            @Valid
            @RequestBody SpecialtyRequest request) {
        SpecialtyResponse updated = specialtyService.updateSpecialty(id, request);
        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK.value(), "Updated specialty successfully", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteSpecialty(@PathVariable Long id) {
        specialtyService.deleteSpecialty(id);
        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK.value(), "Deleted specialty successfully", null));
    }
}
