
package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InItemelement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Md. Meher Dewan on 24 Feb 2025
 */
@Repository
public interface InItemelementRepo extends JpaRepository<InItemelement, Long> {

}
