package com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.FlatDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Flat;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface FlatMapper {

    @Mapping(source = "resident.residentId", target = "flatResidentId")
    FlatDTO flatToFlatDto(Flat flat);

    @Mapping(target = "resident" , ignore = true)
    Flat flatDTOToFlat(FlatDTO flatDTO);
}
