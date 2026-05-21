/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrLeavePaymentDtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface HrLeavePaymentDtlRepo extends JpaRepository<HrLeavePaymentDtl, Long>{
//    @Modifying
//    @Query(value = "DELETE FROM HR_LEAVE_PAYMENT_DTL WHERE LEAVE_PAYMENT_NO=:LEAVE_PAYMENT_NO", nativeQuery = true)
//    public void delete(@Param("LEAVE_PAYMENT_NO") Long leavePaymentNo);
    
}
