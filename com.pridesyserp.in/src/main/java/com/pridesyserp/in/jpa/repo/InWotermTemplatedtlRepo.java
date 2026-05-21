package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InWotermTemplatedtl;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InWotermTemplatedtlRepo extends JpaRepository<InWotermTemplatedtl, Long>{

 @Modifying
    @Query(value = "DELETE FROM IN_WOTERM_TEMPLATEDTL  WHERE TEMPLATE_NO=:TEMPLATE_NO", nativeQuery = true)
    public void delete(@Param("TEMPLATE_NO") Long trmplateNo);

}