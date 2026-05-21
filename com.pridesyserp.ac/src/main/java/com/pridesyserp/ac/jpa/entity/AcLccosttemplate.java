/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.anotation.TableId;
import com.pridesyserp.core.model.Model;

import lombok.Data;

import java.util.List;
import java.util.UUID;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Entity
@Data
@Table(name = "AC_LCCOSTTEMPLATE")
public class AcLccosttemplate extends Model {

	@Id
	@Column
	public Long LCCOSTTEMPLATE_NO;

	@Column(updatable = false)
	public String LCCOSTTEMPLATE_ID;

	@Column
	public String LCCOSTTEMPLATE_NAME;

	@Column
	public String DESCR;

	@Column
	public Long ACTIVE_FLAG;

	@Column
	public Long CURRENCY_NO;

	@Column
	public Long BANK_NO;

	@Column
	public String LC_TYPE;

	@Transient
	public String ISO_CODE;

	@Transient
	public List<AcLccosttemplatedtl> DTL_LIST;

}
