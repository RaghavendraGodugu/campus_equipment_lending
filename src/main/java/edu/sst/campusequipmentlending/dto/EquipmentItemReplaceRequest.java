package edu.sst.campusequipmentlending.dto;

import jakarta.validation.constraints.*;
import java.util.List;

public class EquipmentItemReplaceRequest {

    @NotBlank(message = "Asset name is required")
    @Size(min = 2, max = 100, message = "Asset name must be between 2 and 100 characters after trimming")
    private String assetName;

    @NotBlank(message = "Description is required")
    @Size(min = 5, max = 1000, message = "Description must be between 5 and 1000 characters after trimming")
    private String description;

    @NotNull(message = "Categories is required")
    @Size(min = 0, max = 10, message = "Categories must have between 0 and 10 elements")
    private List<String> categories;

    @NotNull(message = "Owner ID is required")
    @Positive(message = "Owner ID must be a positive integer")
    private Long ownerId;

    public String getAssetName() { return assetName; }

    public void setAssetName(String assetName) { this.assetName = assetName; }

    public String getDescription() { return description; }

    public void setDescription(String description) { this.description = description; }

    public List<String> getCategories() { return categories; }

    public void setCategories(List<String> categories) { this.categories = categories; }

    public Long getOwnerId() { return ownerId; }

    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }
}