package com.pridesyserp.in.jpa.repo;

import com.pridesyserp.in.jpa.entity.InEmpwiseItemCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


/**
 * @author Md. Meher Dewan on 21 September 2025
 */


@Repository
public interface InEmpwiseItemCategoryRepo extends JpaRepository<InEmpwiseItemCategory, Long> {

}