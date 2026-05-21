
package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InBrand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 *
 * @author rajuan
 */
@Repository
public interface InBrandRepo extends JpaRepository<InBrand, Long>{
    
}
