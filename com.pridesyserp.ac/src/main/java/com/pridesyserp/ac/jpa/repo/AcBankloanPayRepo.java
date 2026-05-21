
package com.pridesyserp.ac.jpa.repo;

import com.pridesyserp.ac.jpa.entity.AcBankloanPay;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AcBankloanPayRepo extends JpaRepository<AcBankloanPay, Long> {

}
