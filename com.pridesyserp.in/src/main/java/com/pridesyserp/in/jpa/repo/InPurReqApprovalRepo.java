
package com.pridesyserp.in.jpa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.pridesyserp.in.jpa.entity.InPurReqApproval;
import java.util.List;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author Java
 */
@Repository
public interface InPurReqApprovalRepo extends JpaRepository<InPurReqApproval, Long> {

	@Query(value = "select APPROVAL_NO from IN_PURAPPROVAL where PREQ_NO = :preqNo", nativeQuery = true)
	List findAllByPreqNo(@Param("preqNo") Long preqNo);

	@Modifying
	@Query(value = "DELETE FROM IN_PURAPPROVAL WHERE APPROVAL_NO = :id", nativeQuery = true)
	void deleteByApprovalNo(@Param("id") Long id);

	@Modifying
	@Query(value = "DELETE FROM IN_PURAPPROVAL WHERE PREQ_NO = :preqNo", nativeQuery = true)
	void deleteByPreqNo(@Param("preqNo") Long preqNo);
}
