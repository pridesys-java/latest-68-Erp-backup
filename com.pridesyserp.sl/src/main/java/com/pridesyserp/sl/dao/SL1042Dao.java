/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.dao;

import com.pridesyserp.sl.jpa.entity.SlInTrn;
import com.pridesyserp.sl.jpa.entity.SlInTrndtl;

import java.util.Map;

/**
 * @author Md. Meher Dewan 
 * created on 11-Feb-2025
 */

public interface SL1042Dao extends BaseDao {
    Map inTrnPostInsert(SlInTrn master);
    Map inTrnPreUpdate(SlInTrn master);
    Map inTrnPostUpdate(SlInTrn master);
    Map inTrnPreDelete(SlInTrn master);
    
    Map inTrnDtlPostInsert(SlInTrndtl dtl, SlInTrn master, Long pVoucherFlag);
    Map inTrnDtlPostUpdate(SlInTrndtl dtl, Long pVoucherFlag);
    Map inTrnDtlPreDelete(SlInTrn master, SlInTrndtl dtl, Long pVoucherFlag);
	Map <String, Object> getTrnIdAndTrnType(SlInTrn master);
	Map inTrnVoucherPost(SlInTrn master);
}

