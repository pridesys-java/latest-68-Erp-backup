package com.pridesyserp.fs.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.pridesyserp.fs.jpa.entity.SlCollection;

@Repository
public interface FsCollectionRepo extends JpaRepository<SlCollection, Long> {
	@Modifying
	@Query(value = "DELETE FROM SL_COLLECTION  WHERE SI_NO=:SI_NO", nativeQuery = true)
	public void delete(@Param("SI_NO") Long slNo);
}