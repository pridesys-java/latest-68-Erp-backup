package com.pridesyserp.sa.jpa.repo;

//import com.pridesyserp.sa.jpa.entity.MenuItems;
import com.pridesyserp.sa.jpa.entity.SaCompRepfooter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SaCompRepfooterRepo extends JpaRepository<SaCompRepfooter, Long>{

//    @Modifying
//    @Query(value = "DELETE FROM SA_COMP_REPFOOTER  WHERE COMP_REPFOOTER_NO=:REPFOOTER_NO", nativeQuery = true)
//    public void deleteByReportFooterNo(@Param("REPFOOTER_NO") Long REPFOOTER_NO);
}