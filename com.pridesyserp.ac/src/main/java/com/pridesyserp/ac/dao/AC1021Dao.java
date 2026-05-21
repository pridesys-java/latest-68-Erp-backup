/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.Voucher;
import com.pridesyserp.ac.model.VoucherDtl;

import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pridesys
 */
@Repository
public interface AC1021Dao extends BaseDao {

  //  public List getVouchers(Map<String, Object> params);

    public List<Voucher> saveTransactionChecking(List<Voucher> voucher, Long empNo);
     VoucherDtl saveVoucherDtl(VoucherDtl voucherDtl);

}
