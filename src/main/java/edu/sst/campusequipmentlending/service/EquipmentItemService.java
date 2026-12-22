package edu.sst.campusequipmentlending.service;

import edu.sst.campusequipmentlending.dto.*;
import edu.sst.campusequipmentlending.entity.EquipmentItem;
import edu.sst.campusequipmentlending.entity.LendingDeskProfile;
import edu.sst.campusequipmentlending.exception.ResourceNotFoundException;
import edu.sst.campusequipmentlending.repository.EquipmentItemRepository;
import edu.sst.campusequipmentlending.repository.LendingDeskProfileRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EquipmentItemService {

    private final EquipmentItemRepository equipmentItemRepository;
    private final LendingDeskProfileRepository lendingDeskProfileRepository;

    public EquipmentItemService(EquipmentItemRepository equipmentItemRepository,
                                LendingDeskProfileRepository lendingDeskProfileRepository) {
        this.equipmentItemRepository = equipmentItemRepository;
        this.lendingDeskProfileRepository = lendingDeskProfileRepository;
    }

    public EquipmentItemResponse create(EquipmentItemCreateRequest request) {
        // Verify owner exists
        LendingDeskProfile owner = lendingDeskProfileRepository.findById(request.getOwnerId())
                .orElseThrow(() -> new ResourceNotFoundException("Lending desk profile not found with id: " + request.getOwnerId()));

        EquipmentItem item = new EquipmentItem();
        item.setAssetName(request.getAssetName());
        item.setDescription(request.getDescription());
        item.setCategories(request.getCategories());
        item.setOwner(owner);

        EquipmentItem savedItem = equipmentItemRepository.save(item);
        return toResponseDto(savedItem);
    }

    public List<EquipmentItemResponse> findAll() {
        return equipmentItemRepository.findAll()
                .stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    public EquipmentItemResponse findById(Long id) {
        EquipmentItem item = equipmentItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipment item not found with id: " + id));
        return toResponseDto(item);
    }

    public EquipmentItemResponse replace(Long id, EquipmentItemReplaceRequest request) {
        EquipmentItem existingItem = equipmentItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipment item not found with id: " + id));

        // Verify new owner exists
        if (request.getOwnerId() != null) {
            LendingDeskProfile newOwner = lendingDeskProfileRepository.findById(request.getOwnerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Lending desk profile not found with id: " + request.getOwnerId()));
            existingItem.setOwner(newOwner);
        }

        existingItem.setAssetName(request.getAssetName());
        existingItem.setDescription(request.getDescription());
        existingItem.setCategories(request.getCategories());

        EquipmentItem savedItem = equipmentItemRepository.save(existingItem);
        return toResponseDto(savedItem);
    }

    public EquipmentItemResponse patch(Long id, EquipmentItemPatchRequest request) {
        EquipmentItem existingItem = equipmentItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipment item not found with id: " + id));

        existingItem.setAssetName(request.getAssetName());
        existingItem.setDescription(request.getDescription());
        existingItem.setCategories(request.getCategories());

        // Verify owner if changing
        if (request.getOwnerId() != null) {
            LendingDeskProfile newOwner = lendingDeskProfileRepository.findById(request.getOwnerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Lending desk profile not found with id: " + request.getOwnerId()));
            existingItem.setOwner(newOwner);
        }

        EquipmentItem savedItem = equipmentItemRepository.save(existingItem);
        return toResponseDto(savedItem);
    }

    public List<EquipmentItemResponse> searchByTag(String tag) {
        return equipmentItemRepository.findDistinctByTag(tag)
                .stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    public List<EquipmentItemResponse> findByOwnerId(Long ownerId) {
        // Verify profile exists first
        lendingDeskProfileRepository.findById(ownerId)
                .orElseThrow(() -> new ResourceNotFoundException("Lending desk profile not found with id: " + ownerId));

        return equipmentItemRepository.findByOwner_Id(ownerId)
                .stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    private EquipmentItemResponse toResponseDto(EquipmentItem item) {
        EquipmentItemResponse response = new EquipmentItemResponse();
        response.setId(item.getId());
        response.setAssetName(item.getAssetName());
        response.setDescription(item.getDescription());
        response.setCategories(item.getCategories());
        response.setOwnerId(item.getOwner() != null ? item.getOwner().getId() : null);
        response.setOwnerDeskName(item.getOwner() != null ? item.getOwner().getDeskName() : null);
        return response;
    }
}