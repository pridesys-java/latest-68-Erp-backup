package com.pridesyserp.hr.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pridesyserp.hr.jpa.entity.HrEmpCardList;

@Repository
public interface HrEmpCardListRepo extends JpaRepository<HrEmpCardList, Long> {
	@Modifying
	@Query(value = "DELETE FROM HR_EMPCARD_LIST  WHERE EMP_NO=:EMP_NO", nativeQuery = true)
	public void delete(@Param("EMP_NO") Long empNo);
	
	@Query(value = "SELECT S_HR_EMPCARD_LIST.NEXTVAL FROM DUAL", nativeQuery = true)
	public Long getPk();
	
	@Query(value = "SELECT EMPCARD_LIST_NO FROM HR_EMPCARD_LIST WHERE CARD_NO= :CARD_NO", nativeQuery = true)
	public Long getExixtingPk(@Param("CARD_NO") String cardNo);
}

