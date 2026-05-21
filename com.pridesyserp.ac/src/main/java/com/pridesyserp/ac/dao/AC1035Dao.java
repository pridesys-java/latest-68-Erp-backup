/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import java.sql.Date;
import java.util.List;

//import java.util.Map;
import org.springframework.stereotype.Repository;

@Repository
public interface AC1035Dao extends BaseDao {

    List getData(String token);

    void searchView(String token, String postFlag, Date stDate, Date endDate, Long baNo, Long costNo, Long accNo, Long companyNo);

    List getCoa();

}
