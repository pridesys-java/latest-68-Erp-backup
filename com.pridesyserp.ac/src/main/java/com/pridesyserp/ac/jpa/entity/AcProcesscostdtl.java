/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author Md. Meher Dewan
 */
@Entity
@Table(name = "AC_PROCESSCOSTDTL")
public class AcProcesscostdtl extends Model {

	@Id
	@Column
	public Long PROCESSCOSTDTL_NO;

	@Column
	public Long PROCESSCOST_NO;

	@Column
	public Long ACC_NO;

	@Column
	public Long AMOUNT;

}
