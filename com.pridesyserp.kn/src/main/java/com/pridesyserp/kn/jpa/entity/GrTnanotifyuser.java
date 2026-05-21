package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.util.Date; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="GR_TNANOTIFYUSER") 
public class GrTnanotifyuser extends Model{ 

	@Id
	@Column(updatable = false)
	public Long TNANOTIFYUSER_NO;

	@Column
	public Long TNAACTIVITY_NO;

	@Column
	public Long TNAACTIVITYGROUP_NO;

	@Column
	public Long LEVEL_NO;

	@Column
	public Long TNAUSERGROUP_NO;

	@Column
	public Long REMINDER_FLAG;

	@Column
	public Long REMINDER_LEAD_DAY;

	@Column
	public Long DELAY_NOTIFY_FLAG;

	@Column
	public Long DELAY_DAY;

	@Column
	public Long SMS_FLAG;

	@Column
	public Long EMIAL_FLAG;

	@Column
	public Long MESSAGEBOX_FLAG;

	@Column
	public Long DELAY_NOTIFY_UPTO;

} 
