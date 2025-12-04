package com.codewithkansal.organizationservice.dto;

import java.time.LocalDateTime;



public class OrganizationDto {

    public OrganizationDto(Long id, String organizationDescription, String organizationName, String organizationCode, LocalDateTime createdDate) {
        this.id = id;
        this.organizationDescription = organizationDescription;
        this.organizationName = organizationName;
        this.organizationCode = organizationCode;
        this.createdDate = createdDate;
    }

    private Long id;
    private String organizationName;
    private String organizationDescription;
    private String organizationCode;
    private LocalDateTime createdDate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrganizationName() {
        return organizationName;
    }

    public void setOrganizationName(String organizationName) {
        this.organizationName = organizationName;
    }

    public String getOrganizationDescription() {
        return organizationDescription;
    }

    public void setOrganizationDescription(String organizationDescription) {
        this.organizationDescription = organizationDescription;
    }

    public String getOrganizationCode() {
        return organizationCode;
    }

    public void setOrganizationCode(String organizationCode) {
        this.organizationCode = organizationCode;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }
}
