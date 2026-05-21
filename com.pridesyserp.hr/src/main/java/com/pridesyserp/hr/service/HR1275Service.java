package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrJobNotice;
import com.pridesyserp.hr.jpa.entity.HrJobNoticeDtl;
import com.pridesyserp.hr.jpa.repo.HrJobNoticeDtlRepo;
import com.pridesyserp.hr.jpa.repo.HrJobNoticeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.pridesyserp.hr.jpa.entity.HrJobnoticedtlquotainfo;
import com.pridesyserp.hr.jpa.repo.HrJobnoticedtlquotainfoRepo;
import java.util.List;
import com.pridesyserp.hr.jpa.entity.HrJobnoticedtledu;
import com.pridesyserp.hr.jpa.entity.SaAppsetApproval;
import com.pridesyserp.hr.jpa.repo.HrJobnoticedtleduRepo;
import com.pridesyserp.hr.jpa.repo.SaAppsetApprovalRepo;
import java.util.ArrayList;
//#IMPORT_SECTION#

/**
 *
 * @author rajuan
 */
@Service
public class HR1275Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrJobNoticeRepo masterRepo;

    @Autowired
    HrJobNoticeDtlRepo dtlRepo;

    @Autowired
    HrJobnoticedtlquotainfoRepo hrJobnoticedtlquotainfoRepo;

    @Autowired
    HrJobnoticedtleduRepo hrJobnoticedtleduRepo;

    @Autowired
    KeyDao keyDao;

    @Autowired
    SaAppsetApprovalRepo saAppsetApprovalRepo;

    @Transactional
    public HrJobNotice saveJobNotice(HrJobNotice master) {
        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(master);
            master.JOBNOTICE_ID = keyDao.getId("HR_JOBNOTICE", "JOBNOTICE_ID", 1L);
        }
        master = modelService.save(masterRepo, master);

        if (master.DTL_LIST != null) {

            master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);

            for (HrJobNoticeDtl jobNotice : master.DTL_LIST) {

                if (jobNotice.QUOTA_INFO_LIST != null) {
                    for (HrJobnoticedtlquotainfo quota : jobNotice.QUOTA_INFO_LIST) {
                        quota.JOBNOTICEDTL_NO = jobNotice.JOBNOTICEDTL_NO;
//                    saveJobnoticedtlQuota(jobNotice.QUOTA_INFO_LIST);
//                    saveJobnoticedtlEducation(jobNotice.EDU_INFO_LIST);
                    }
                    saveJobnoticedtlQuota(jobNotice.QUOTA_INFO_LIST);
                }

                if (jobNotice.EDU_INFO_LIST != null) {
                    for (HrJobnoticedtledu edu : jobNotice.EDU_INFO_LIST) {
                        edu.JOBNOTICEDTL_NO = jobNotice.JOBNOTICEDTL_NO;
//                    saveJobnoticedtlQuota(jobNotice.QUOTA_INFO_LIST);
//                    saveJobnoticedtlEducation(jobNotice.EDU_INFO_LIST);
                    }
                    saveJobnoticedtlEducation(jobNotice.EDU_INFO_LIST);
                }
            }
        }

        return master;
    }

    @Transactional
    public HrJobNotice deleteJobNotice(HrJobNotice master) {
        // delete dtl data
        if (master.DTL_LIST != null) {
            for (HrJobNoticeDtl dtl : master.DTL_LIST) {
                dtlRepo.deleteById(dtl.JOBNOTICEDTL_NO);
            }
        }
        // delete master data
        masterRepo.deleteById(master.JOBNOTICE_NO);
        return master;
    }

    @Transactional
    public List<HrJobnoticedtlquotainfo> saveJobnoticedtlQuota(List<HrJobnoticedtlquotainfo> data) {
        return modelService.saveDtls(hrJobnoticedtlquotainfoRepo, data);
    }

    @Transactional
    public List<HrJobnoticedtledu> saveJobnoticedtlEducation(List<HrJobnoticedtledu> data) {
        return modelService.saveDtls(hrJobnoticedtleduRepo, data);
    }

    @Transactional
    public List<SaAppsetApproval> saveApprovalPath(List<SaAppsetApproval> data) {

        List<SaAppsetApproval> resultApprovalList = new ArrayList<>();

        List approvalNoList = saAppsetApprovalRepo.findAllByRefPkNo(data.get(0).REF_PK_NO);

        if (!approvalNoList.isEmpty()) {
            approvalNoList.forEach(approvalNo -> {
                saAppsetApprovalRepo.deleteByApprovalNo(Long.parseLong(approvalNo.toString()));
            });
        }

        for (SaAppsetApproval approval : data) {
            modelService.bindAccessInfoWithNoWhenInsert(approval);
            approval = modelService.save(saAppsetApprovalRepo, approval);
            resultApprovalList.add(approval);
        }

        return resultApprovalList;
    }

    //#API_SECTION#
}
