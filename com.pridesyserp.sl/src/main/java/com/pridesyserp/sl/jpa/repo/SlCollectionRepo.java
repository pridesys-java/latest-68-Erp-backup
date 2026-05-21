package com.pridesyserp.sl.jpa.repo;

import com.pridesyserp.sl.jpa.entity.SlCollection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface SlCollectionRepo extends JpaRepository<SlCollection, Long> {
	@Modifying
	@Query(value = "DELETE FROM SL_COLLECTION  WHERE SI_NO=:SI_NO", nativeQuery = true)
	public void delete(@Param("SI_NO") Long slNo);
}