package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrLoanadvSalExcp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Md. Meher Dewan
 */

@Repository
public interface HrLoanadvSalExcpRepo extends JpaRepository<HrLoanadvSalExcp, Long> {
}
