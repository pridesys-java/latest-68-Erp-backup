/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.Appprivilege;
import com.pridesyserp.ac.model.Appset;
import com.pridesyserp.ac.model.AppsetDtl;
import com.pridesyserp.ac.model.Appuser;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface AC1290Dao {

    Appset saveAppset(Appset data);

    AppsetDtl saveAppsetDtl(AppsetDtl data);

    Appprivilege saveAppprivilege(Appprivilege data);

    Appuser saveAppuser(Appuser data);

    Map procCreateNewBu(Long appsetNo, String buName, Long buNo);

    Map procCopyUser(Long openLov, Long copyUserNo, Long userNo);
    
    String appsetDelete(Long appsetNo);
    
    String appsetDeleteDtl(Long appsetDtlNo);

}
