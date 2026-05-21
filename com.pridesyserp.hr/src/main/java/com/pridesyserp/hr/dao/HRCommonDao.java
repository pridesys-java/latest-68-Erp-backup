/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dao;

import java.util.List;

/**
 *
 * @author LENOVO
 */
public interface HRCommonDao extends BaseDao {

  List getChangeBusinessUnit(Long userNo, Long companyno, String privNo);
  List getConig();
}
