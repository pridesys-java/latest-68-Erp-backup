package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrAppInfoCom;
import com.pridesyserp.hr.jpa.entity.HrAppinfoComMember;
import com.pridesyserp.hr.jpa.repo.HrAppInfoComRepo;
import com.pridesyserp.hr.jpa.repo.HrAppinfoComMemberRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author rajuan
 */
@Service
public class HR1277Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrAppInfoComRepo comRepo;

    @Autowired
    HrAppinfoComMemberRepo memberRepo;

    public List<HrAppInfoCom> saveCommittee(List<HrAppInfoCom> dataList) {
        return modelService.saveDtls(comRepo, dataList);
    }

    public List<HrAppinfoComMember> saveCommitteeMember(List<HrAppinfoComMember> dataList) {
        return modelService.saveDtls(memberRepo, dataList);
    }

}
