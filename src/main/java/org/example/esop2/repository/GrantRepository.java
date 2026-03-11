package org.example.esop2.repository;

import jakarta.transaction.Transactional;
import jakarta.websocket.server.PathParam;
import org.example.esop2.entity.GrantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
@Modifying
@Transactional
public interface GrantRepository extends JpaRepository<GrantEntity, BigInteger> {
    @Query(value = "from GrantEntity where planId=:planId")
    List<GrantEntity>getGrantEntityByPlanId(BigInteger planId);

    @Query(value="from GrantEntity where planId=:planId and grantStatus=:gs and allocationStatus=:as")
    List<GrantEntity>getGrantsByPlanIdAndGrantStatusAndAllocationStatus(@Param("pId") BigInteger planId,
                                                       @Param("gs") String grandStatus,
                                                       @Param("as") String allocationStatus);
    @Query(value = "update GrantEntity set grantStatus=:gs, grantDate=:gd where altkey IN: altKeyList")
    void updateGrantByGrantStatusAndGrantDateAndAltKey(String grandStatus,
                                                            Date grantDate,
                                                            List<BigInteger> altKeyList);

    @Query("update GrantEntity set grantStatus = :grantStatus where g.altkey = :altkey")
    @Modifying
    void updateGrantStatusByAltkey(String grantStatus, BigInteger altkey);

    @Query("update GrantEntity set grantStatus=: grantStatus where altKey=: ")
    void getAcceptedByAltKey(String acceptedValue, Date AcceptedDate, List<BigInteger>altkey);
}
