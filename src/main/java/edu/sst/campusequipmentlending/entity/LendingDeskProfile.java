package edu.sst.campusequipmentlending.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "lending_desk_profiles")
public class LendingDeskProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Desk name is required")
    @Column(name = "desk_name", nullable = false)
    private String deskName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @NotBlank(message = "Equipment summary is required")
    @Column(name = "equipment_summary", nullable = false)
    private String equipmentSummary;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "lending_desk_categories", joinColumns = @JoinColumn(name = "desk_profile_id"))
    @Column(name = "category")
    private List<String> supportedCategories;

    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL, orphanRemoval = false, fetch = FetchType.LAZY)
    private List<EquipmentItem> equipmentItems;

    public LendingDeskProfile() {
    }

    public LendingDeskProfile(Long id, String deskName, String email, String equipmentSummary, List<String> supportedCategories) {
        this.id = id;
        this.deskName = deskName;
        this.email = email;
        this.equipmentSummary = equipmentSummary;
        this.supportedCategories = supportedCategories;
    }

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getDeskName() { return deskName; }

    public void setDeskName(String deskName) { this.deskName = deskName; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public String getEquipmentSummary() { return equipmentSummary; }

    public void setEquipmentSummary(String equipmentSummary) { this.equipmentSummary = equipmentSummary; }

    public List<String> getSupportedCategories() { return supportedCategories; }

    public void setSupportedCategories(List<String> supportedCategories) { this.supportedCategories = supportedCategories; }

    public List<EquipmentItem> getEquipmentItems() { return equipmentItems; }

    public void setEquipmentItems(List<EquipmentItem> equipmentItems) { this.equipmentItems = equipmentItems; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LendingDeskProfile that = (LendingDeskProfile) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}