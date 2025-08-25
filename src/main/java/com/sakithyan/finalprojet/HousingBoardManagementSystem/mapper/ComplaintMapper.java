package com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.ComplaintDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.Complaint;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ComplaintMapper {

    @Mapping(source = "resident.residentId", target = "residentId")
    ComplaintDTO complaintToComplaintDTO(Complaint complaint);

    @Mapping(source = "residentId", target = "resident.residentId")
    Complaint complaintDTOToComplaint(ComplaintDTO complaintDTO);
}
