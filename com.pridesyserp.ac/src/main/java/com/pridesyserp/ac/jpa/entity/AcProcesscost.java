/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.anotation.TableId;
import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Entity
@Table(name = "AC_PROCESSCOST")
public class AcProcesscost extends Model {

	@Id
	@Column
	public Long PROCESSCOST_NO;

	@Column
	public Long OVERHEAD_COST;

	@Column
	@TableId
	public String PROCESSCOST_ID;

	@Column
	public Long PROCESS_NO;

	@Column
	public Date START_DATE;

	@Column
	public Date END_DATE;

	@Column
	public Long SUB_PROCESS_NO;

	@Column
	public Long SAM;

	@Column
	public Long CPM;

	@Transient
	public List<AcProcesscostdtl> DTL_LIST;

	@Transient
	public List<AcProcesscostLinewise> AC_PROCESSCOST_LINEWISE;

}
