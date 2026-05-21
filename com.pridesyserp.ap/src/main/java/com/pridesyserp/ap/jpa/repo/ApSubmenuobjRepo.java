package com.pridesyserp.ap.jpa.repo;

import com.pridesyserp.ap.jpa.entity.ApSubmenuobj;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ApSubmenuobjRepo extends JpaRepository<ApSubmenuobj, Long>{

    @Modifying
    @Query(value = "DELETE AP_SUBMENUOBJ t WHERE t.PARENT_OBJ_NO = :OBJ_NO", nativeQuery = true)
    public void deleteChilds(Long OBJ_NO);
}