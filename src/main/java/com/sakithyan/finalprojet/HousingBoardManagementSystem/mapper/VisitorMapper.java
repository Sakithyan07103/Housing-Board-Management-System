package com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.VisitorDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Visitor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface VisitorMapper {

    @Mapping(source = "resident.residentId", target = "visitorResidentId")
    VisitorDTO visitorToVisitorDTO(Visitor visitor);

    @Mapping(source = "visitorResidentId", target = "resident.residentId")
    Visitor visitorDTOToVisitor(VisitorDTO visitorDTO);
}
