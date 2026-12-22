package edu.sst.campusequipmentlending.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.util.List;
import java.util.Objects;

public class LendingDeskProfileReplaceRequest {

    private String deskName;
    private String email;
    private String equipmentSummary;
    private List<String> supportedCategories;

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
        LendingDeskProfileReplaceRequest that = (LendingDeskProfileReplaceRequest) o;
        return Objects.equals(deskName, that.deskName) &&
                Objects.equals(email, that.email) &&
                Objects.equals(equipmentSummary, that.equipmentSummary) &&
                Objects.equals(supportedCategories, that.supportedCategories);
    }

    @Override
    public int hashCode() {
        return Objects.hash(deskName, email, equipmentSummary, supportedCategories);
    }
}