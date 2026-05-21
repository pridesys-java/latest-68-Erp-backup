/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SA_GRANTSEARCHPRIV")
public class SaSearchingPrivilege extends Model{
    
    @Id
    @Column(updatable = false)
    public Long GR_SEARCH_NO;

    @Column
    public String GR_SEARCH_ID;
    
    @Column
    public Long PRIV_NO;

    @Column
    public Long USER_NO;

    @Column
    public Long EMP_NO;
    
    @Column
    public Date GRANT_DT;
    
    @Column
    public String FIELD_NAME;

    @Column
    public Long SALARY_FROM;
    
    @Column
    public Long SALARY_TO;
    
}
