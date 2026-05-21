/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.model.Voucher;
import com.pridesyserp.ac.model.VoucherDtl;
import java.util.List;

/**
 *
 * @author pridesys
 */
public interface AC1010Service {

    public List<Voucher> saveUnpostedTransaction(List<Voucher> voucherList, String postDateType, Long unApproveFlag);

    List<VoucherDtl> saveVoucherDtl(List<VoucherDtl> dataList);
}
