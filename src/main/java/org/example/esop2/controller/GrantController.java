package org.example.esop2.controller;

import org.example.esop2.DTO.GrantDTO;
import org.example.esop2.repository.AppResponseDTO;
import org.example.esop2.service.GrantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigInteger;
import java.util.List;

public class GrantController {
   //public AppResponseDTO processuploadGrant(@RequestBody List<GrantDTO> grantDTOList){
      //  return null;
        @Autowired
        private GrantService grantService;

       /* @RequestMapping(value = "/uploadGrants")
        public AppResponseDTO processuploadGrant(@RequestBody List<GrantDTO> dtoList) {
            return grantService.processUploadGrant(GrantDTO List);
        }
        @RequestMapping(value = "/getGrants")
        public AppResponseDTO getGrants() {
            return grantService.processGetGrants();*/
        }
        @RequestMapping("/getGrantbyId/{altKey}")
        public AppResponseDTO getGrantById(@PathVariable BigInteger altKey){
            return null;
        }
        @RequestMapping("/getGrantbyId/{planId}")
        public AppResponseDTO getGrantById(@PathVariable BigInteger planId){
        return null;
        }
        @RequestMapping("/getGrantbyId/{planId}/getGrantStatus/{gs}")
        public AppResponseDTO getGrantsByPlanIdAndGrantStatusAndAllocationStatus
                (@PathVariable("planId") BigInteger planId
                @PathVariable("grandStatus") String grandStatus
                 @PathVariable("as")  String allocationStatus){
        return grantService.processgetGrantById();
    }
    @RequestMapping("/getGrantbyId/{altKey}/getGrantStatus/{gs}/getGrantdate/{gd}")
     public AppResponseDTO getGrantBy

}
