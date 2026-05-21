
package com.pridesyserp.in.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.pridesyserp.in.jpa.entity.InPurAppTemplateDtl;

/**
 *
 * @author Java
 */
@Repository
public interface InPurAppTemplateDtlRepo extends JpaRepository<InPurAppTemplateDtl, Long>{
    
}
