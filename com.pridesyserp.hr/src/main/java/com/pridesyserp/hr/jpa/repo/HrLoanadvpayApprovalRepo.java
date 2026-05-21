package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrLoanadvpayApproval;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface HrLoanadvpayApprovalRepo extends JpaRepository<HrLoanadvpayApproval, Long>{

    @Modifying
    @Query(value = "SELECT APPROVAL_NO FROM HR_LOANADVPAY_APPROVAL WHERE LOANADVPAY_ORDER_NO =:payOrderNo", nativeQuery = true)
    List findAllApprovalNoByPayOrderNo(Long payOrderNo);
}