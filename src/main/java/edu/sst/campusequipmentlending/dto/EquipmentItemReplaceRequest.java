package edu.sst.campusequipmentlending.dto;

import jakarta.validation.constraints.NotBlank;
import java.util.List;
import java.util.Objects;

public class EquipmentItemReplaceRequest {

    private String assetName;
    private String description;
    private List<String> categories;
    private Long ownerId;

    public String getAssetName() { return assetName; }

    public void setAssetName(String assetName) { this.assetName = assetName; }

    public String getDescription() { return description; }

    public void setDescription(String description) { this.description = description; }

    public List<String> getCategories() { return categories; }

    public void setCategories(List<String> categories) { this.categories = categories; }

    public Long getOwnerId() { return ownerId; }

    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != getClass()) return false;
        EquipmentItemReplaceRequest that = (EquipmentItemReplaceRequest) o;
        return Objects.equals(assetName, that.assetName) &&
                Objects.equals(description, that.description) &&
                Objects.equals(categories, that.categories) &&
                Objects.equals(ownerId, that.ownerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(assetName, description, categories, ownerId);
    }
}