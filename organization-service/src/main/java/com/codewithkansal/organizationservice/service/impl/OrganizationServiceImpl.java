package com.codewithkansal.organizationservice.service.impl;

import com.codewithkansal.organizationservice.dto.OrganizationDto;
import com.codewithkansal.organizationservice.entity.Organization;
import com.codewithkansal.organizationservice.mapper.OrganizationMapper;
import com.codewithkansal.organizationservice.repository.OrganizationRepository;
import com.codewithkansal.organizationservice.service.OrganizationService;
import org.springframework.stereotype.Service;

@Service
public class OrganizationServiceImpl implements OrganizationService {

    private OrganizationRepository organizationRepository;

    public OrganizationServiceImpl(OrganizationRepository organizationRepository){
        this.organizationRepository=organizationRepository;
    }
    @Override
    public OrganizationDto saveOrganization(OrganizationDto organizationDto) {

        // convert OrganizationDto into Organization jpa entity
        Organization organization = OrganizationMapper.mapToOrganization(organizationDto);

        Organization savedOrganization = organizationRepository.save(organization);

        return OrganizationMapper.mapToOrganizationDto(savedOrganization);
    }

    @Override
    public OrganizationDto getOrganizationByCode(String organizationCode) {
        Organization organization = organizationRepository.findByOrganizationCode(organizationCode);
        return OrganizationMapper.mapToOrganizationDto(organization);
    }
}
