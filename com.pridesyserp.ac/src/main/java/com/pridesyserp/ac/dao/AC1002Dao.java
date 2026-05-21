/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.AccountPolicy;
import com.pridesyserp.ac.model.AccountPolicyDtl;
import com.pridesyserp.ac.model.BillEmployee;
import com.pridesyserp.ac.model.BillProvision;
import com.pridesyserp.ac.model.Config;
import com.pridesyserp.ac.model.VoucherType;
import com.pridesyserp.ac.model.Post;
import com.pridesyserp.ac.model.HeadIdentity;
import com.pridesyserp.ac.model.Employee;
import com.pridesyserp.ac.model.ConProvisionAccounts;
import com.pridesyserp.ac.model.ConvEmployees;
import com.pridesyserp.ac.model.VoucherReportConfig;

import org.springframework.stereotype.Repository;

/**
 *
 * @author pridesys
 */
@Repository
public interface AC1002Dao extends BaseDao {

    VoucherType saveVoucherTypes(VoucherType vType);

    Post savePosts(Post postType);

    HeadIdentity saveHeadidentitys(HeadIdentity headIdentity);

    Employee saveVoucherList(Employee voucherList);

    Config saveConfig(Config config);

    ConProvisionAccounts saveConProvAcc(ConProvisionAccounts conProvAcc);

    ConvEmployees saveConvEmp(ConvEmployees convEmp);

    BillProvision saveBillProv(BillProvision billProv);

    BillEmployee saveBillEmp(BillEmployee billEmployee);

    AccountPolicy saveAccPolicy(AccountPolicy acctPolicy);

    AccountPolicyDtl saveAccPolicyDtls(AccountPolicyDtl acctPolicyDtl);

    String removePolicy(String buAccno);

    VoucherReportConfig saveVoucherReportConfig(VoucherReportConfig vType);

}
