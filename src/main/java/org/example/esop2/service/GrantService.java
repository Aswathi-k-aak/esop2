package org.example.esop2.service;

import org.example.esop2.DTO.GrantDTO;
import org.example.esop2.repository.AppResponseDTO;

import java.math.BigInteger;
import java.util.List;

public interface GrantService {
    AppResponseDTO uploadGrant(List<GrantDTO> grantDTOList);

    AppResponseDTO getAllGrants();

    AppResponseDTO processUploadGrant(List<GrantDTO> grantDTOList);

    AppResponseDTO processGetGrants();

    AppResponseDTO processGetGrantByPlanId(BigInteger planId);
    public AppResponseDTO processGetGrantByPlanIdAndGrantStatusAndAllocationStatus
            (BigInteger planId, String grantStatus, String allocationStatus);
    public AppResponseDTO processApproveGrants(List<BigInteger>altKey);
}
