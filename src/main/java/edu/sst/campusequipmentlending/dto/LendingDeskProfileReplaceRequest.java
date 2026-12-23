package edu.sst.campusequipmentlending.dto;

import jakarta.validation.constraints.*;
import java.util.List;

public class LendingDeskProfileReplaceRequest {

    @NotBlank(message = "Desk name is required")
    @Size(min = 2, max = 100, message = "Desk name must be between 2 and 100 characters after trimming")
    private String deskName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    @Size(max = 254, message = "Email must not exceed 254 characters")
    private String email;

    @NotBlank(message = "Equipment summary is required")
    @Size(min = 5, max = 1000, message = "Equipment summary must be between 5 and 1000 characters after trimming")
    private String equipmentSummary;

    @NotNull(message = "Supported categories is required")
    @Size(min = 0, max = 10, message = "Supported categories must have between 0 and 10 elements")
    private List<String> supportedCategories;

    public String getDeskName() { return deskName; }

    public void setDeskName(String deskName) { this.deskName = deskName; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public String getEquipmentSummary() { return equipmentSummary; }

    public void setEquipmentSummary(String equipmentSummary) { this.equipmentSummary = equipmentSummary; }

    public List<String> getSupportedCategories() { return supportedCategories; }

    public void setSupportedCategories(List<String> supportedCategories) { this.supportedCategories = supportedCategories; }
}