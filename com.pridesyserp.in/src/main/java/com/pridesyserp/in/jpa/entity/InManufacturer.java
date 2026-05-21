package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.anotation.TableId;
import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_MANUFACTURER")
public class InManufacturer extends Model {

	@Id
	@Column(updatable = false)
	public Long MANUFACTURER_NO;

	@TableId
	@Column
	public String MANUFACTURER_ID;

	@Column
	public String MANUFACTURER_NAME;

	@Column
	public String COMPANY_NAME;

	@Column
	public String DESCRIPTION;

	@Column
	public String ADDR1;

	@Column
	public String ADDR2;

	@Column
	public String MOBILE;

	@Column
	public String PHONE1;

	@Column
	public String PHONE2;

	@Column
	public String FAX;

	@Column
	public String E_MAIL;

	@Column
	public String WEB;

	@Column
	public String CONTACT_PERSON;

	@Column
	public String CP_JOBTITLE;

	@Column
	public String CP_PHONE;

	@Column
	public String REMARKS;

	@Column
	public Long FOREIGN_FLAG;

	@Column
	public Long MANUFECTURER_FLAG;

	@Column
	public Long ACTIVE_STAT;

	@Column
	public Long ACC_NO;

}
