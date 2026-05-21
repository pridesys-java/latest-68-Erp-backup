/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.Voucher;
import com.pridesyserp.ac.model.VoucherDtl;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pridesys
 */
@Repository
public interface AC1010Dao extends BaseDao {

    List<Voucher> saveUnpostedTransaction(List<Voucher> voucherList, String postDateType, Long unApproveFlag, Long empNo);

    VoucherDtl saveVoucherDtl(VoucherDtl voucherDtl);
}
