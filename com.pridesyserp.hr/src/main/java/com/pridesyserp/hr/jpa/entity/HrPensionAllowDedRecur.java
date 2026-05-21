/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="HR_PENSION_ALLOW_DED_RECUR")
public class HrPensionAllowDedRecur extends Model{
    
    
	@Id
	@Column(updatable = false)
	public Long PENSION_ALLOW_DED_RECUR_NO;

	@Column
	public Long PENSION_ELEMENT_NO;

	@Column
	public Date START_DATE;

	@Column
	public Long PPO_NO;

	@Column
	public Long AMT;

	@Column
	public Date END_DATE;

	@Column
	public String REMARKS;

	@Column
	public Long ACTIVE_STAT;

	@Column
	public Long WITH_SAL;

    
}
