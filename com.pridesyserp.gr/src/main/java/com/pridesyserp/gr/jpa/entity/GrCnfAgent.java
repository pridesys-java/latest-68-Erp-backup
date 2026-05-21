package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.util.Date; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="GR_CNF_AGENT") 
public class GrCnfAgent extends Model{ 

	@Id
	@Column(updatable = false)
	public Long CNF_AGENT_NO;

	@Column
	public String CNF_AGENT_NAME;

	@Column
	public String CNF_AGENT_ALIAS;

	@Column
	public String ADDRESS;

	@Column
	public String PHONE;

	@Column
	public String FAX;

	@Column
	public String EMAIL;

	@Column
	public String CP;

	@Column
	public String WEB;

	@Column
	public Long LOGIN_USER_NO_1;

	@Column
	public Long LOGIN_USER_NO_2;

	@Column
	public Long LOGIN_USER_NO_3;

} 
