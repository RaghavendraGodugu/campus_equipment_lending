package edu.sst.campusequipmentlending.dto;

import java.util.List;
import java.util.Objects;

public class EquipmentItemResponse {

    private Long id;
    private String assetName;
    private String description;
    private List<String> categories;
    private Long ownerId;
    private String ownerDeskName;

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getAssetName() { return assetName; }

    public void setAssetName(String assetName) { this.assetName = assetName; }

    public String getDescription() { return description; }

    public void setDescription(String description) { this.description = description; }

    public List<String> getCategories() { return categories; }

    public void setCategories(List<String> categories) { this.categories = categories; }

    public Long getOwnerId() { return ownerId; }

    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }

    public String getOwnerDeskName() { return ownerDeskName; }

    public void setOwnerDeskName(String ownerDeskName) { this.ownerDeskName = ownerDeskName; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != getClass()) return false;
        EquipmentItemResponse that = (EquipmentItemResponse) o;
        return Objects.equals(id, that.id) &&
                Objects.equals(assetName, that.assetName) &&
                Objects.equals(description, that.description) &&
                Objects.equals(categories, that.categories) &&
                Objects.equals(ownerId, that.ownerId) &&
                Objects.equals(ownerDeskName, that.ownerDeskName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, assetName, description, categories, ownerId, ownerDeskName);
    }
}