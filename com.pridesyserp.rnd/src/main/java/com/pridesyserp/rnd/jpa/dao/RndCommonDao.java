///*
// * To change this license header, choose License Headers in Project Properties.
// * To change this template file, choose Tools | Templates
// * and open the template in the editor.
// */
//package com.pridesyserp.rnd.jpa.dao;
//
//
//import com.pridesyserp.core.exception.AppEx;
//import com.pridesyserp.rnd.jpa.model.JubaTestItem;
//import com.pridesyserp.rnd.jpa.model.JubaTestItemDtl;
//import java.util.List;
//import java.util.Map;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
//import org.springframework.stereotype.Repository;
//
//@Repository(value = "rndCommonDao")
//public class RndCommonDao {
//    @Autowired private NamedParameterJdbcTemplate db;
//    
//    public JubaTestItem saveItem(JubaTestItem item){
//        Map<String,Object> pram=item.toMapForCreate();
//        StringBuilder sql=new StringBuilder();
//        sql.append(" INSERT INTO JUBA_TEST_ITEM (TEST_NOO, TEST_ID, TEST_NAME,SS_CREATOR, SS_CREATED_ON, COMPANY_NO, SS_OG_NO) ");
//        sql.append(" VALUES (:TEST_NO, :TEST_ID, :TEST_NAME,:SS_CREATOR, :SS_CREATED_ON, :COMPANY_NO, :SS_OG_NO) ");
//        if(db.update(sql.toString(),pram)!=1) throw new AppEx(AppEx.CODE.DB.CANT_INSERT, " insertion failed on "+item.getTableName());
//        return item;
//    }
//    
//    public JubaTestItem updateItem(JubaTestItem item){
//        Map<String,Object> pram=item.toMapForUpdate();
//        StringBuilder sql=new StringBuilder();
//        sql.append("  UPDATE BMS.JUBA_TEST_ITEM ");
//        sql.append("  SET    TEST_ID        = :TEST_ID, ");
//        sql.append("         TEST_NAME      = :TEST_NAME, ");
//        sql.append("         SS_MODIFIER    = :SS_MODIFIER, ");
//        sql.append("         SS_MODIFIED_ON = :SS_MODIFIED_ON ");
//        sql.append("  WHERE  TEST_NO        = :TEST_NO ");
//
//        db.update(sql.toString(),pram);
//        return item;
//    }
//    
//    
//    public int deleteItem(Long testNo){
//       return db.getJdbcTemplate().update( " delete from  JUBA_TEST_ITEM where TEST_NO=?",testNo);
//    }
//    
//    
//    
//    
//    public JubaTestItemDtl saveItemsDtl(JubaTestItemDtl dtl){
//        Map<String,Object> pram=dtl.toMapForCreate();
//        StringBuilder sql=new StringBuilder();
//        sql.append(" INSERT INTO JUBA_TEST_ITEM_DTL (TEST_DTL_NO, TEST_NO, TEST_DTL_NAME,SS_CREATOR, SS_CREATED_ON,COMPANY_NO, SS_OG_NO)  ");
//        sql.append(" VALUES (:TEST_DTL_NO, :TEST_NO, :TEST_DTL_NAME,:SS_CREATOR, :SS_CREATED_ON,:COMPANY_NO, :SS_OG_NO)  ");
//        db.update(sql.toString(), pram);
//        return dtl;
//    }
//    
//    
//    public JubaTestItemDtl updateItemsDtl(JubaTestItemDtl dtl){
//        Map<String,Object> pram=dtl.toMapForUpdate();
//        StringBuilder sql=new StringBuilder();
//        sql.append("        UPDATE JUBA_TEST_ITEM_DTL ");
//        sql.append(" SET    TEST_NO        = :TEST_NO, ");
//        sql.append("        TEST_DTL_NAME  = :TEST_DTL_NAME, ");
//        sql.append("        SS_MODIFIER    = :SS_MODIFIER, ");
//        sql.append("        SS_MODIFIED_ON = :SS_MODIFIED_ON ");
//        sql.append(" WHERE  TEST_DTL_NO    = :TEST_DTL_NO ");
//        db.update(sql.toString(), pram);
//        return dtl;
//    }
//    
//    
//    public int deleteItemsDtlByDtlNo(Long TEST_DTL_NO){
//        return db.getJdbcTemplate().update(" DELETE FROM JUBA_TEST_ITEM_DTL WHERE  TEST_DTL_NO    = ? ",TEST_DTL_NO);
//    }
//   
//    public int deleteItemsDtlByMasterNo(Long TEST_NO){
//        return db.getJdbcTemplate().update(" DELETE FROM JUBA_TEST_ITEM_DTL WHERE  TEST_NO    = ? ",TEST_NO);
//    }
//}
