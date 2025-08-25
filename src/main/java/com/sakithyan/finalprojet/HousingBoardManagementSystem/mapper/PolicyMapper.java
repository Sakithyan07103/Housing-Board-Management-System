package com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper;


import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.PolicyDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Policy;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PolicyMapper {

    PolicyDTO PolicyToPolicyDTO(Policy policy);

    Policy PolicyDTOToPolicy(PolicyDTO policyDTO);

    List<PolicyDTO> PolicyListToPolicyDtoList(List<Policy> policies);
}

