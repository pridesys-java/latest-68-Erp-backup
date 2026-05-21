/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.fs.dao;


import java.util.Map;

import com.pridesyserp.fs.jpa.entity.InTrn;
import com.pridesyserp.fs.jpa.entity.InTrndtl;

/**
 * @author Md. Meher Dewan 
 * created on 14 July 2025
 */

public interface Fs1001Dao extends BaseDao {
    Map inTrnPostInsert(InTrn master);
    Map inTrnPreUpdate(InTrn master);
    Map inTrnPostUpdate(InTrn master);
    Map inTrnPreDelete(InTrn master);
    
    Map inTrnDtlPostInsert(InTrndtl dtl, InTrn master, Long pVoucherFlag);
    Map inTrnDtlPostUpdate(InTrndtl dtl, Long pVoucherFlag);
    Map inTrnDtlPreDelete(InTrn master, InTrndtl dtl, Long pVoucherFlag);
	Map <String, Object> getTrnIdAndTrnType(InTrn master);
	Map inTrnVoucherPost(InTrn master);
	Map inTrnDtlPreInsert(InTrn master, InTrndtl dtl);
	Map inTrnDtlPreUpdate(InTrn master, InTrndtl dtl);
}

