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
public interface AC1004Dao extends BaseDao {

    Voucher saveVoucher(Voucher voucher);

    Map saveVoucherDtl(Voucher voucher);

    Map<String, Object> postVoucherClearing(Long COMPANY_NO, Long USER_NO, Long EMP_NO, Map<String, Object> params);

    String voucherDelete(String vNo);
    VoucherDtl clearingVoucherDTl(VoucherDtl params);
    VoucherDtl clearing(VoucherDtl params);
   // Voucher saveVoidVoucherDtl(Voucher voucher);
    VoucherDtl saveVoidVoucher(VoucherDtl voucher);
    
    List saveVoidVoucher(Long vNo);

	void processVoucherMailGenerate(Voucher voucher, Double dr, Double cr);
    
}
