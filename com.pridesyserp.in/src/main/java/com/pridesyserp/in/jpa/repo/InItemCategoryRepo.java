package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InItemCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
@Repository
public interface InItemCategoryRepo extends JpaRepository<InItemCategory, Long>{
 @Modifying
    @Query(value = "UPDATE IN_ITEM_CATEGORY\n"
            + "    SET FA = :FA\n"
            + "    WHERE CATEGORY_NO IN (SELECT CATEGORY_NO FROM  IN_ITEM_CATEGORY L\n"
            + "    START WITH L.SUBCATEGORY_OF =  :SUBCATEGORY_OF\n"
            + "    CONNECT BY PRIOR L.CATEGORY_NO=L.SUBCATEGORY_OF)", nativeQuery = true)
    public void update(@Param("FA") Long fa,@Param("SUBCATEGORY_OF") Long subCategotyOf);
    
    @Modifying
    @Query(value = "UPDATE IN_ITEM_CATEGORY\n"
            + "    SET FA = :FA\n"
            + "    WHERE CATEGORY_NO IN (SELECT CATEGORY_NO FROM  IN_ITEM_CATEGORY L\n"
            + "    START WITH L.SUBCATEGORY_OF =  null \n"
            + "    CONNECT BY PRIOR L.CATEGORY_NO=L.SUBCATEGORY_OF)", nativeQuery = true)
    public void updateBySub(@Param("FA") Long fa);
}