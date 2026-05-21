
package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InStoretype;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InStoretypeRepo extends JpaRepository<InStoretype, Long>{
    
}
