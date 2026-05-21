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
 * @author LENOVO
 */

public interface IN1070Dao extends BaseDao {
    Map procDataDelete(InTrndtl dtlTrn);
    Map procDataDelete(InTrndtl dtlTrn, InTrn trn);
    void inCommTrndtlPreUpdate(InTrndtl dtlTrn, InTrn master);
	void inCommTrndtlPreDelete(InTrndtl dtlTrn, InTrn master);
	void itemsrlPreUpdate(InTrn master, InTrndtl trndtl, InItemsrl itemsrlDtl);
	void itemsrlPreDelete(InTrn master, InTrndtl trndtl, InItemsrl itemsrlDtl);
	void locationPreUpdate(InTrn master, InTrndtl trndtl, InLocation locDtl);
	void locationPreDelete(InTrn master, InTrndtl trndtl, InLocation locDtl);
}


