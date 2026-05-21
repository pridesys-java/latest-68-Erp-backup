/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SA_ALLOW_USER")
public class SaAllowUser extends Model{
        
    @Id
    @Column(updatable = false)
    public Long ALLOW_NO;

    @Column
    public String ALLOW_ID;
    
    @Column
    public Long USER_NO;

    @Column
    public Long ALLOW_USER_NO;

    @Column
    public Long ALLOW_TYPE_NO;

    @Column
    public Long ACTIVE_STAT;

    
}
