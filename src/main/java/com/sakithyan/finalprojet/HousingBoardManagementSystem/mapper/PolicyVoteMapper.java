package com.sakithyan.finalprojet.HousingBoardManagementSystem.mapper;

import com.sakithyan.finalprojet.HousingBoardManagementSystem.dto.PolicyVoteDTO;
import com.sakithyan.finalprojet.HousingBoardManagementSystem.model.PolicyVote;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PolicyVoteMapper {

    @Mapping(source = "policy.policyId", target = "policyId")
    @Mapping(source = "resident.residentId", target = "residentId")
    PolicyVoteDTO policyVoteTopolicyVoteDTO(PolicyVote policyVote);

    @Mapping(target = "policy", ignore = true)
    @Mapping(target = "resident", ignore = true)
    PolicyVote policyVoteDTOToPolicyVote(PolicyVoteDTO policyVoteDTO);

    List<PolicyVoteDTO> policyVoteListToDTOList(List<PolicyVote> votes);
}
