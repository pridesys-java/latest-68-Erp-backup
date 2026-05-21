/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.model;

import java.sql.Date;
import java.util.List;

/**
 *
 * @author LENOVO
 */
public class AppsetDtl extends Model {
    //@Table(name = "SA_APPSETDTL")  

    public Long APPSETDTL_NO;
    public Long APPSET_NO;
    public String TASK_NAME;
    public Long STATUS_NO;
    public Long NEXT_STATUS_NO;
    public Long SCHEDULE_FLAG;
    public Long REVISE_STATUS_NO;
    public Long CAN_EDIT_UPTO_STATUS;
    public Long CAN_OPEN_LC_AFTER_STATUS;
    public Long SIGNATURE_TYPE_NO;

    public Long IF_DIGITAL_SIGNATURE;
    public Long IF_INITIATOR_DEPT_APP;

    public String TASK_TYPE;
    public String SIGNATURE_HEAD;
    public Long DEVHEAD_CHANGE_FLAG;
    public Long DEV_CHANGE_FLAG;
    public Long QC_CHANGE_FLAG;
    public Long SIGNATURE_SERIAL;

    //Non DB
    public String COMPANY_NAME;
    public String BU_NAME;
    public String PRIV_NAME;
   
    
    
    
  public List<Appprivilege> DTL_LIST_PRIVILAGE;
  public List<Appuser> DTL_LIST_USER;

}
