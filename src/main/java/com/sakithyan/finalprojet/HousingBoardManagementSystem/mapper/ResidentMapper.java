package com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.ResidentDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Resident;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ResidentMapper {

    @Mapping(source = "flat.flatNum", target = "residentFlatNum")
    ResidentDTO ResidentToResidentDTO(Resident resident);

    @Mapping(target = "flat", ignore = true)
    Resident ResidentDTOToResident(ResidentDTO residentDTO);
}
