package edu.sst.campusequipmentlending.controller;

import edu.sst.campusequipmentlending.dto.*;
import edu.sst.campusequipmentlending.exception.DuplicateEmailException;
import edu.sst.campusequipmentlending.exception.ResourceNotFoundException;
import edu.sst.campusequipmentlending.service.LendingDeskProfileService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profiles")
public class LendingDeskProfileController {

    private final LendingDeskProfileService lendingDeskProfileService;

    public LendingDeskProfileController(LendingDeskProfileService lendingDeskProfileService) {
        this.lendingDeskProfileService = lendingDeskProfileService;
    }

    @PostMapping
    public ResponseEntity<LendingDeskProfileResponse> create(@Valid @RequestBody LendingDeskProfileCreateRequest request) {
        LendingDeskProfileResponse response = lendingDeskProfileService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<LendingDeskProfileResponse>> findAll() {
        List<LendingDeskProfileResponse> responses = lendingDeskProfileService.findAll();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LendingDeskProfileResponse> findById(@PathVariable Long id) {
        LendingDeskProfileResponse response = lendingDeskProfileService.findById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LendingDeskProfileResponse> replace(@PathVariable Long id, @Valid @RequestBody LendingDeskProfileReplaceRequest request) {
        LendingDeskProfileResponse response = lendingDeskProfileService.replace(id, request);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<LendingDeskProfileResponse> patch(@PathVariable Long id, @Valid @RequestBody LendingDeskProfilePatchRequest request) {
        LendingDeskProfileResponse response = lendingDeskProfileService.patch(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<List<LendingDeskProfileResponse>> searchByTag(@RequestParam String tag) {
        List<LendingDeskProfileResponse> responses = lendingDeskProfileService.searchByTag(tag);
        return ResponseEntity.ok(responses);
    }
}