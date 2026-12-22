package edu.sst.campusequipmentlending.controller;

import edu.sst.campusequipmentlending.dto.*;
import edu.sst.campusequipmentlending.exception.ResourceNotFoundException;
import edu.sst.campusequipmentlending.service.EquipmentItemService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/listings")
public class EquipmentItemController {

    private final EquipmentItemService equipmentItemService;

    public EquipmentItemController(EquipmentItemService equipmentItemService) {
        this.equipmentItemService = equipmentItemService;
    }

    @PostMapping
    public ResponseEntity<EquipmentItemResponse> create(@Valid @RequestBody EquipmentItemCreateRequest request) {
        EquipmentItemResponse response = equipmentItemService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<EquipmentItemResponse>> findAll() {
        List<EquipmentItemResponse> responses = equipmentItemService.findAll();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EquipmentItemResponse> findById(@PathVariable Long id) {
        EquipmentItemResponse response = equipmentItemService.findById(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EquipmentItemResponse> replace(@PathVariable Long id, @Valid @RequestBody EquipmentItemReplaceRequest request) {
        EquipmentItemResponse response = equipmentItemService.replace(id, request);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<EquipmentItemResponse> patch(@PathVariable Long id, @Valid @RequestBody EquipmentItemPatchRequest request) {
        EquipmentItemResponse response = equipmentItemService.patch(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<List<EquipmentItemResponse>> searchByTag(@RequestParam String tag) {
        List<EquipmentItemResponse> responses = equipmentItemService.searchByTag(tag);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/by-owner/{ownerId}")
    public ResponseEntity<List<EquipmentItemResponse>> findByOwnerId(@PathVariable Long ownerId) {
        List<EquipmentItemResponse> responses = equipmentItemService.findByOwnerId(ownerId);
        return ResponseEntity.ok(responses);
    }
}