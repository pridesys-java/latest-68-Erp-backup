package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrAppInterview;
import com.pridesyserp.hr.jpa.entity.HrExamCenterAllot;
import com.pridesyserp.hr.jpa.entity.HrInterview;
import com.pridesyserp.hr.jpa.entity.SaAppsetApproval;
import com.pridesyserp.hr.jpa.repo.HrAppInterviewRepo;
import com.pridesyserp.hr.jpa.repo.HrExamCenterAllotRepo;
import com.pridesyserp.hr.jpa.repo.HrInterviewRepo;
import com.pridesyserp.hr.jpa.repo.SaAppsetApprovalRepo;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author rajuan
 */
@Service
public class HR1051Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrAppInterviewRepo appInterviewRepo;

    @Autowired
    HrInterviewRepo interviewRepo;

    @Autowired
    HrExamCenterAllotRepo examCenterAllotRepo;

    @Autowired
    SaAppsetApprovalRepo saAppsetApprovalRepo;

    public List<HrInterview> saveInterview(List<HrInterview> dataList) {
        return modelService.saveDtls(interviewRepo, dataList);
    }

    public List<HrAppInterview> saveAppInterview(List<HrAppInterview> dataList) {
        return modelService.saveDtls(appInterviewRepo, dataList);
    }

    public List<HrExamCenterAllot> saveExamCenterAllotment(List<HrExamCenterAllot> dataList) {

        /*
        List<HrExamCenterAllot> formattedList = new ArrayList();

        
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss", Locale.ENGLISH);
        Date date;

        for (HrExamCenterAllot data : dataList) {

            try {
                date = format.parse(data.ST_TIME);
                data.START_TIME = date;
                
                date = format.parse(data.ED_TIME);
                data.END_TIME = date;
                
                formattedList.add(data);
            } catch (ParseException ex) {
                Logger.getLogger(HR1051Service.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
         */
        return modelService.saveDtls(examCenterAllotRepo, dataList);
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

}
