package edu.sst.campusequipmentlending.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "equipment_items")
public class EquipmentItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Asset name is required")
    @Column(name = "asset_name", nullable = false)
    private String assetName;

    @NotBlank(message = "Description is required")
    @Column(name = "description", nullable = false)
    private String description;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "equipment_categories", joinColumns = @JoinColumn(name = "equipment_item_id"))
    @Column(name = "category")
    private List<String> categories;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", nullable = false)
    private LendingDeskProfile owner;

    public EquipmentItem() {
    }

    public EquipmentItem(Long id, String assetName, String description, List<String> categories, LendingDeskProfile owner) {
        this.id = id;
        this.assetName = assetName;
        this.description = description;
        this.categories = categories;
        this.owner = owner;
    }

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getAssetName() { return assetName; }

    public void setAssetName(String assetName) { this.assetName = assetName; }

    public String getDescription() { return description; }

    public void setDescription(String description) { this.description = description; }

    public List<String> getCategories() { return categories; }

    public void setCategories(List<String> categories) { this.categories = categories; }

    public LendingDeskProfile getOwner() { return owner; }

    public void setOwner(LendingDeskProfile owner) { this.owner = owner; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EquipmentItem that = (EquipmentItem) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}