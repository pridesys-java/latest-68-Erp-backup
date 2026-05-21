package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrEmppayrollIni;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Md. Meher Dewan on 31st July 2025
 */

@Repository
public interface HrEmppayrollIniRepo extends JpaRepository<HrEmppayrollIni, Long> {
}