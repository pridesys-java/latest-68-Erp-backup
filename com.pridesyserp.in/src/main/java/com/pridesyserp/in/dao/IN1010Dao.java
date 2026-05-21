/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.dao;

import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface IN1010Dao extends BaseDao {

    Map processTrnDtlPostInsert(InTrndtl dtlTrn);

    Map processItemSrlStock(InTrn master);

    Map processFabsrlDataDelete(InItemsrl master);

    Map processFabsrlData2Delete(InItemsrl master);

   // Map processLocSrlDat0Delete(InItemsrl master);

    Map srlRcvChk(InItemsrl master);
    
     Map processLocSrlDat0Delete(InLocation master);

}
