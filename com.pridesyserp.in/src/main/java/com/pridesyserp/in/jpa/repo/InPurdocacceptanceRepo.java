package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InPurdocacceptance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InPurdocacceptanceRepo extends JpaRepository<InPurdocacceptance, Long>{
@Modifying
    @Query(value = "UPDATE IN_PURDOCACCEPTANCE\n"
            + "   SET ACC_NO = :ACC_NO\n"            
            + " WHERE ACCEPTANCE_NO = :ACCEPTANCE_NO", nativeQuery = true)
    public void updateAccNo(@Param("ACC_NO") Long accNo, @Param("ACCEPTANCE_NO") Long acceptanceno);

}