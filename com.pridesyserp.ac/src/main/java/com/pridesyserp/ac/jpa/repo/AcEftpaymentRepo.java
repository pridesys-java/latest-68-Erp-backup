package com.pridesyserp.ac.jpa.repo;

import com.pridesyserp.ac.jpa.entity.AcEftpayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
/**
 *
 * @author Md. Meher Dewan
 */

@Repository
public interface AcEftpaymentRepo extends JpaRepository<AcEftpayment, Long>{
    
}
