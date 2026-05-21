package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrPrlComMember;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface HrPrlComMemberRepo extends JpaRepository<HrPrlComMember, Long> {

    @Modifying
    @Query(value = "SELECT PRL_COMMITE_MEMBER_NO FROM HR_PRL_COM_MEMBER WHERE PRL_COM_NO = :id", nativeQuery = true)
    List findAllByPrlComNo(Long id);

    @Modifying
    @Query(value = "DELETE FROM HR_PRL_COM_MEMBER WHERE PRL_COMMITE_MEMBER_NO = :id", nativeQuery = true)
    void deleteAllByComNo(Long id);
}
