package com.pridesyserp.gr.jpa.repo;

import com.pridesyserp.gr.jpa.entity.GrBilldependency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface GrBilldependencyRepo extends JpaRepository<GrBilldependency, Long>{@Modifying
    @Query(value = "DELETE FROM GR_BILLDEPENDENCY  WHERE PI_NO=:PI_NO", nativeQuery = true)
    public void delete(@Param("PI_NO") Long piNo);
}
