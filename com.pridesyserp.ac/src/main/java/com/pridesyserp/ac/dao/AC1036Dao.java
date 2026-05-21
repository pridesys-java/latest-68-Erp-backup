/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

//import java.sql.Date;
import java.util.List;
//import java.util.Map;
import org.springframework.stereotype.Repository;

@Repository
public interface AC1036Dao extends BaseDao {

   
    List getSearchData(String vId, String narration, String stDate, String endDate,
            Long accNo, Long cheque, String bkName, Long costNo, Long baNo,Integer chkBa);

}
