/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.google.common.collect.HashBiMap;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1186Dao;
import com.pridesyserp.hr.jpa.entity.HrAdvReqApproval;
import com.pridesyserp.hr.jpa.entity.HrAdvReqApprovalMember;
import com.pridesyserp.hr.jpa.entity.HrLoanAdvReqCom;
import com.pridesyserp.hr.jpa.entity.HrLoanadvreq;
import com.pridesyserp.hr.jpa.repo.HrAdvReqApprovalComMemberRepo;
import com.pridesyserp.hr.jpa.repo.HrAdvReqApprovalComRepo;
import com.pridesyserp.hr.jpa.repo.HrAdvReqApprovalRepo;
import com.pridesyserp.hr.jpa.repo.HrAttendanceRepo;
import com.pridesyserp.hr.jpa.repo.HrLoanAdvReqDocVerRepo;
import com.pridesyserp.hr.jpa.repo.HrLoanadvreqRepo;
import com.pridesyserp.hr.jpa.repo.HrMovementRepo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1186Service {

    @Autowired
    AuthService auth;

    @Autowired
    HrAttendanceRepo masterRepo;

    @Autowired
    HrMovementRepo dtlRepo;

    @Autowired
    SpRepo spRepo;

    @Autowired
    HrAdvReqApprovalRepo approvalRepo;

    @Autowired
    HrAdvReqApprovalComRepo approvalComRepo;

    @Autowired
    HrAdvReqApprovalComMemberRepo memberRepo;

    @Autowired
    HrLoanadvreqRepo applicationRepo;

    @Autowired
    ModelService modelService;

    @Autowired
    HR1186Dao dao;

    @Autowired
    HrLoanAdvReqDocVerRepo docVerRepo;

    @Transactional
    public HrLoanAdvReqCom saveLoanApprovalCommittee(HrLoanAdvReqCom master) {
        int memberDeleteFlag = 0;

        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(master);
            master = modelService.save(approvalComRepo, master);
        } else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
            master = modelService.save(approvalComRepo, master);
        }

        if (master.MEMBER_LIST != null && !master.MEMBER_LIST.isEmpty()) {

            for (HrAdvReqApprovalMember member : master.MEMBER_LIST) {
                if (member.SQL_STATE != Model.SQL_STATE_UPDATE && member.SQL_STATE != Model.SQL_STATE_DELETE
                        && member.SQL_STATE != Model.SQL_STATE_NO_ACTION && memberDeleteFlag == 0) {
                    memberDeleteFlag++;
                    //delete existing data
                    deleteExistingData(master);
                }

                if (member.SQL_STATE == Model.SQL_STATE_INSERT) {
                    member.LOANADVREQ_COM_NO = master.pickNo();

                    modelService.bindAccessInfoWithNoWhenInsert(member);
                    member = modelService.save(memberRepo, member);
//                    System.out.println("member:: " + member);
                } else if (member.SQL_STATE == Model.SQL_STATE_UPDATE) {

                    member = modelService.save(memberRepo, member);
                } else if (member.SQL_STATE == Model.SQL_STATE_DELETE) {
//                    member = modelService.save(memberRepo, member);
                    memberRepo.deleteLoanAdvComMember(member.LOANADVREQ_COMMITE_MEMBER_NO);
//                    memberRepo.deleteById(member.LOANADVREQ_COMMITE_MEMBER_NO);
                }
            }

        }

        if (master.APPLICATION_LIST != null && !master.APPLICATION_LIST.isEmpty()) {

            for (HrLoanadvreq application : master.APPLICATION_LIST) {
                application.LOANADVREQ_COM_NO = master.pickNo();
                if (application.SQL_STATE == Model.SQL_STATE_INSERT) {
                    modelService.bindAccessInfoWithNoWhenInsert(application);
                    application = modelService.save(applicationRepo, application);
//                    System.out.println("member:: " + member);
                } else if (application.SQL_STATE == Model.SQL_STATE_UPDATE) {
                    application = modelService.save(applicationRepo, application);
                } else if (application.SQL_STATE == Model.SQL_STATE_DELETE) {
                    applicationRepo.deleteLoanAdvReq(application.LOANADVREQ_NO);
                    applicationRepo.deleteById(application.LOANADVREQ_NO);
                }
            }

        }
        /*
        if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
            try {
                //check if approved/denied child exist do not delete
                boolean dataFound = checkIfDataExist(master);

                if (dataFound) {
                    System.out.println("dataFound: " + dataFound);
                    return master;
                }
                //delete member data
                deleteExistingData(master);
                System.out.println("member data deleted");

                //delete approval data
//                deleteAprrovalData(master);
//                System.out.println("approval data deleted");
                // delete master
                approvalComRepo.deleteById(master.pickNo());
                System.out.println("master data deleted. ID : " + master.pickNo());

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

        }
         */
        return master;
    }

    @Transactional
    public int deleteLoanApprovalCommitteeMember(long id) {
        memberRepo.deleteById(id);
        return 1;
    }

    @Transactional
    public boolean deleteLoanApprovalCommittee(HrLoanAdvReqCom master) {
        //check if approved/denied child exist do not delete
        boolean dataFound = checkIfDataExist(master);

        if (dataFound) {
            System.out.println("dataFound: " + dataFound);
            return false;
        }
        //delete member data
        deleteExistingData(master);
        System.out.println("member data deleted");

        //delete approval data
        deleteAprrovalData(master);
        System.out.println("approval data deleted");

        // delete master
        approvalComRepo.deleteById(master.pickNo());
        System.out.println("master data deleted. ID : " + master.pickNo());

        return true;
    }

    @Transactional
    public Map procHodAdd(Map<String, Object> data) {

        return dao.procHodAdd(data);
    }

    @Transactional
    public Map procHodReject(Map<String, Object> data) {

        return dao.procHodReject(data);
    }

    @Transactional
    public List<HrAdvReqApproval> saveApprovalList(List<HrAdvReqApproval> approvalList) {

        List<HrAdvReqApproval> resultApprovalList = new ArrayList();

        HrAdvReqApproval advReqApproval = approvalList.get(0);

        List approvalNoList = approvalRepo.findAllApprovalNoByLoanAdvReqComNo(advReqApproval.LOANADVREQ_COM_NO);

        if (!approvalNoList.isEmpty()) {
            for (Object approvalNo : approvalNoList) {
                approvalRepo.deleteByApprovalNo(Long.parseLong(approvalNo.toString()));
            }
        }

        for (HrAdvReqApproval approval : approvalList) {
            approval.SQL_STATE = 1L;
            modelService.bindAccessInfoWithNoWhenInsert(approval);
            approval = modelService.save(approvalRepo, approval);
            resultApprovalList.add(approval);
        }

        return resultApprovalList;
    }

    @Transactional
    private void deleteExistingData(HrLoanAdvReqCom data) {

        List dataList = memberRepo.findAllByComNo(data.LOANADVREQ_COM_NO);

        if (!dataList.isEmpty()) {
            dataList.forEach(t -> {
                memberRepo.deleteAllByComNo(Long.parseLong(t.toString()));
            });
        }
    }

    @Transactional
    private void deleteApplicationData(HrLoanAdvReqCom data) {

        List dataList = applicationRepo.findAllByReqComNo(data.LOANADVREQ_COM_NO);

        if (!dataList.isEmpty()) {
            dataList.forEach(t -> {

                //delete doc ver data
                deleteDocVerData(Long.parseLong(t.toString()));
                System.out.println("doc data deleted");

                applicationRepo.deleteLoanAdvReq(Long.parseLong(t.toString()));
            });
        }
    }

    @Transactional
    private void deleteDocVerData(Long id) {

        List dataList = docVerRepo.findAllMemNoByLoanAdvReqNo(id);

        if (!dataList.isEmpty()) {
            dataList.forEach(t -> {
                docVerRepo.deleteByLoanAdvReqNo(Long.parseLong(t.toString()));
            });
        }
    }

    @Transactional
    private void deleteAprrovalData(HrLoanAdvReqCom data) {

        List approvalNoList = approvalRepo.findAllApprovalNoByLoanAdvReqComNo(data.LOANADVREQ_COM_NO);

        if (!approvalNoList.isEmpty()) {
            for (Object approvalNo : approvalNoList) {
                approvalRepo.deleteByApprovalNo(Long.parseLong(approvalNo.toString()));
            }
        }
    }

    @Transactional
    public List<HrLoanadvreq> saveLoanAdvanceRequisition(List<HrLoanadvreq> dataList) {

        List<HrLoanadvreq> cList = new ArrayList();

        for (HrLoanadvreq data : dataList) {
            data.PARTIAL_AMT = (data.SUGGESTED_AMT * data.PARTIAL_PCT) / 100;

            cList.add(data);
        }
        return modelService.saveDtls(applicationRepo, cList);
    }

    private boolean checkIfDataExist(HrLoanAdvReqCom master) {
        Map params = new HashMap<>();

        params.put("P_LOANADVREQ_COM_NO", master.LOANADVREQ_COM_NO);
        params.put("P_CALL_TYPE", 0);
        params.put("P_LOANADVREQ_STAT", "A");

        List approvedList = spRepo.callFunctionForList("FG_HR1186_LOANADVREQ_REGAPP", params);

        if (!approvedList.isEmpty()) {
            return true;
        } else {
            params.put("P_LOANADVREQ_STAT", "D");
            List deniedList = spRepo.callFunctionForList("FG_HR1186_LOANADVREQ_REGAPP", params);

            if (!deniedList.isEmpty()) {
                return true;
            }
        }
        return false;
    }
}
