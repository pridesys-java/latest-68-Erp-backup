/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.dao;

import java.sql.Date;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public interface AC1107Dao extends BaseDao {

   

    Map createVoucher(Long billNo,Long supplierNo,Double invoiceValue,Long postFlag,Long vNo,Date glpostEntryDate,Date glpostDate,Long companyNo, Long empNo);
    
}
