package edu.sst.campusequipmentlending.service;

import edu.sst.campusequipmentlending.dto.*;
import edu.sst.campusequipmentlending.entity.LendingDeskProfile;
import edu.sst.campusequipmentlending.exception.DuplicateEmailException;
import edu.sst.campusequipmentlending.exception.ResourceNotFoundException;
import edu.sst.campusequipmentlending.repository.LendingDeskProfileRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LendingDeskProfileService {

    private final LendingDeskProfileRepository lendingDeskProfileRepository;

    public LendingDeskProfileService(LendingDeskProfileRepository lendingDeskProfileRepository) {
        this.lendingDeskProfileRepository = lendingDeskProfileRepository;
    }

    public LendingDeskProfileResponse create(LendingDeskProfileCreateRequest request) {
        // Check for duplicate email
        if (findByEmail(request.getEmail()) != null && !findByEmail(request.getEmail()).getEmail().equals(request.getEmail())) {
            throw new DuplicateEmailException("A lending desk profile with this email already exists");
        }

        LendingDeskProfile profile = new LendingDeskProfile();
        profile.setDeskName(request.getDeskName());
        profile.setEmail(request.getEmail());
        profile.setEquipmentSummary(request.getEquipmentSummary());
        profile.setSupportedCategories(request.getSupportedCategories());

        LendingDeskProfile savedProfile = lendingDeskProfileRepository.save(profile);
        return toResponseDto(savedProfile);
    }

    public List<LendingDeskProfileResponse> findAll() {
        return lendingDeskProfileRepository.findAll()
                .stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    public LendingDeskProfileResponse findById(Long id) {
        LendingDeskProfile profile = lendingDeskProfileRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lending desk profile not found with id: " + id));
        return toResponseDto(profile);
    }

    public LendingDeskProfileResponse replace(Long id, LendingDeskProfileReplaceRequest request) {
        LendingDeskProfile existingProfile = lendingDeskProfileRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lending desk profile not found with id: " + id));

        // Check for duplicate email (excluding current profile)
        LendingDeskProfile existingWithEmail = findByEmail(request.getEmail());
        if (existingWithEmail != null && !existingWithEmail.getId().equals(id)) {
            throw new DuplicateEmailException("A lending desk profile with this email already exists");
        }

        existingProfile.setDeskName(request.getDeskName());
        existingProfile.setEmail(request.getEmail());
        existingProfile.setEquipmentSummary(request.getEquipmentSummary());
        existingProfile.setSupportedCategories(request.getSupportedCategories());

        LendingDeskProfile savedProfile = lendingDeskProfileRepository.save(existingProfile);
        return toResponseDto(savedProfile);
    }

    public LendingDeskProfileResponse patch(Long id, LendingDeskProfilePatchRequest request) {
        LendingDeskProfile existingProfile = lendingDeskProfileRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lending desk profile not found with id: " + id));

        // Check for duplicate email (excluding current profile)
        LendingDeskProfile existingWithEmail = findByEmail(request.getEmail());
        if (existingWithEmail != null && !existingWithEmail.getId().equals(id)) {
            throw new DuplicateEmailException("A lending desk profile with this email already exists");
        }

        existingProfile.setDeskName(request.getDeskName());
        existingProfile.setEmail(request.getEmail());
        existingProfile.setEquipmentSummary(request.getEquipmentSummary());
        existingProfile.setSupportedCategories(request.getSupportedCategories());

        LendingDeskProfile savedProfile = lendingDeskProfileRepository.save(existingProfile);
        return toResponseDto(savedProfile);
    }

    public List<LendingDeskProfileResponse> searchByTag(String tag) {
        return lendingDeskProfileRepository.findDistinctByTag(tag)
                .stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    private LendingDeskProfile findByEmail(String email) {
        return lendingDeskProfileRepository.findByEmailIgnoreCase(email).orElse(null);
    }

    private LendingDeskProfileResponse toResponseDto(LendingDeskProfile profile) {
        LendingDeskProfileResponse response = new LendingDeskProfileResponse();
        response.setId(profile.getId());
        response.setDeskName(profile.getDeskName());
        response.setEmail(profile.getEmail());
        response.setEquipmentSummary(profile.getEquipmentSummary());
        response.setSupportedCategories(profile.getSupportedCategories());
        return response;
    }
}