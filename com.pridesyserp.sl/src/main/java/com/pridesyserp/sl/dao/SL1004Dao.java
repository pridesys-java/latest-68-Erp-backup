/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.dao;

import com.pridesyserp.sl.dto.SL1004DtlDto;
import com.pridesyserp.sl.dto.SL1004Dto;
import com.pridesyserp.sl.jpa.entity.SlReturn;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface SL1004Dao extends BaseDao {

    SL1004Dto saveSlreturn(SL1004Dto slReturn);

    SL1004DtlDto saveSlIReturndtl(SL1004DtlDto invDtl);

    Map procPostDatabaseCommit(SlReturn master);

    Map savePost(SlReturn slreturn);
    
    Map delete(SlReturn master);
    
    Map procAfterSave(SlReturn master);
}
