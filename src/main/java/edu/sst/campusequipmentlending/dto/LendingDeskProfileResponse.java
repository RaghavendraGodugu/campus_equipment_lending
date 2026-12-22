package edu.sst.campusequipmentlending.dto;

import java.util.List;
import java.util.Objects;

public class LendingDeskProfileResponse {

    private Long id;
    private String deskName;
    private String email;
    private String equipmentSummary;
    private List<String> supportedCategories;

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != getClass()) return false;
        LendingDeskProfileResponse that = (LendingDeskProfileResponse) o;
        return Objects.equals(id, that.id) &&
                Objects.equals(deskName, that.deskName) &&
                Objects.equals(email, that.email) &&
                Objects.equals(equipmentSummary, that.equipmentSummary) &&
                Objects.equals(supportedCategories, that.supportedCategories);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, deskName, email, equipmentSummary, supportedCategories);
    }
}