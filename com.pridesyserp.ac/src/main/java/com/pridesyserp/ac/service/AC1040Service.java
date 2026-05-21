/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.model.Reference;
import com.pridesyserp.ac.model.RefCompany;
import java.util.List;


//import java.util.Map;
/**
 *
 * @author pridesys
 */
public interface AC1040Service {

    Reference saveReference(Reference reference);

    List<RefCompany> saveRefCompany(List<RefCompany> RefCompanyList);
}
