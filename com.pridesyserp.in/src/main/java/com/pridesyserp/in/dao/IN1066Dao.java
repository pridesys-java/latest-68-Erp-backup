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


/**
 *
 * @author LENOVO
 */
public interface IN1066Dao extends BaseDao {
	 void in1066TrndPostInsert(InTrndtl dtl);
	 void in1066TrndPostUpdate(InTrndtl dtl);
	 void in1066TrndPreDelete(InTrndtl dtl);
	 
	 void in1066ItemsrlPostInsert(InTrn master, InItemsrl srlDtl);
	 void in1066ItemsrlPreUpdate(InTrn master, InItemsrl srlDtl);
	 void in1066ItemsrlPostUpdate(InTrn master, InItemsrl srlDtl);
	 void in1066ItemsrlPostDelete(InItemsrl srlDtl);
	 
	 void in1066LocPostInsert(InTrn master, InLocation locDtl);
	 void in1066LocPostDelete(InTrn master, InLocation locDtl);
}
