package org.example.esop2.service;
import lombok.RequiredArgsConstructor;

import org.example.esop2.DTO.GrantDTO;
import org.example.esop2.entity.GrantEntity;
import org.example.esop2.repository.AppResponseDTO;
import org.example.esop2.repository.GrantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GrantServiceImpl implements GrantService {

    private final GrantRepository grantRepository;

    @Override
    public AppResponseDTO processUploadGrant(List<GrantDTO> grantDTOList) {
        AppResponseDTO appResponseDTO = null;
        try {
            List<GrantEntity> grantEntityList =
                    grantDTOList.stream()
                            .map(GrantEntity::new)
                            .collect(Collectors.toList());
            grantEntityList = grantRepository.saveAll(grantEntityList);
            appResponseDTO=new AppResponseDTO()
        } catch (Exception exception) {
            appResponseDTO = new AppResponseDTO("200", "ERROR", exception.getMessage(), null);
        }
        return appResponseDTO;

    }

    @Override
    public AppResponseDTO processGetGrants() {
        AppResponseDTO appResponseDTO = null;
        try {
            List<GrantEntity> grantEntityList=
                    grantRepository.findAll();
            grantEntityList = grantRepository.saveAll(grantEntityList);
            appResponseDTO = new AppResponseDTO("200", "SUCCESS", null, grantEntityList);
        } catch (Exception exception) {
            appResponseDTO = new AppResponseDTO("200", "ERROE", exception.getMessage(), null);
        }
        return appResponseDTO;
    }

    @Override
    public AppResponseDTO processGetGrantByPlanId(BigInteger planId) {
        return null;
    }

    @Override
    public AppResponseDTO processGetGrantByPlanIdAndGrantStatusAndAllocationStatus(BigInteger planId, String grantStatus, String allocationStatus) {
        return null;
    }

    @Override
    public AppResponseDTO processgetGrantById(BigInteger altkey) {
        AppResponseDTO appResponseDTO = null;
        try {
            Optional<GrantEntity> grantEntityOptional=
                    grantRepository.findById(altkey);
            appResponseDTO = new AppResponseDTO("200", "SUCCESS", null, grantEntityOptional.get());
        } catch (Exception exception) {
            appResponseDTO = new AppResponseDTO("200", "ERROR", exception.getMessage(), null);
        }
        return appResponseDTO;
    }
    @Override
    public AppResponseDTO processGetGrantByPlaniIdAndGrantStatusAndAlloctionStatus
            (BigInteger planId,String grantStatus,String allocationStatus){
        AppResponseDTO appResponseDTO=null;
        try{
            List<GrantEntity>grantEntityList=grantRepository.getGrantsByPlanIdAndGrantStatusAndAllocationStatus(planId, grantStatus, allocationStatus);
            appResponseDTO=new AppResponseDTO("200","SUCCUSS",null,grantEntityList);

        } catch (Exception exception) {
            appResponseDTO=new AppResponseDTO("200", "ERROR", exception.getMessage(), null);
        }
        return appResponseDTO;
    }
    @Override
    public AppResponseDTO processApproveGrants(List<BigInteger>altKeyList){
        AppResponseDTO appResponseDTO=null;
        try{
            grantRepository.updateGrantStatusByAltkey("APPROVED",new Date(),altKeyList);
            appResponseDTO= new AppResponseDTO("200","SUCCESS",null,null);
        } catch (Exception e) {
            appResponseDTO=new AppResponseDTO("500","error",exception.getMessage(),null);
        }
    }
    @Override
    public AppResponseDTO processAcceptGrants(List<BigInteger>altKeyList);
    AppResponseDTO appResponseDTO=null;
    try{
        grantRepository.updateGrantStatusByAltkey("YES",new Date(),altKeyList);
        appResponseDTO= new AppResponseDTO("200","SUCCESS",null,null);
    } catch (Exception exception) {
        appResponseDTO=new AppResponseDTO("500","error",exception.getMessage(),null);
    }
    }

}
