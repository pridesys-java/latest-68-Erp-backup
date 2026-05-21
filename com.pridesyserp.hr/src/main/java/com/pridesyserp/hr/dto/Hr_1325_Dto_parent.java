/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.dto;

import java.sql.Date;
import java.util.List;
import javax.persistence.Transient;

/**
 *
 * @author Md. Muhaiminul Islam
 */
public class Hr_1325_Dto_parent {
    
public Long ELEMENT_NO;

public Long FUEL_BILL_MST_NO;

public Date EFFECTIVE_DATE;

@Transient
public List<Hr_1325_Dto_Child> Hr_1325_Dto_Child;
    
}
