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
@Table(name = "BM_CURRENCYRATE")
public class SaCurrencyRate extends Model{
    
    @Id
    @Column(updatable = false)
    public Long RATE_NO;

    @Column
    public Long LOCAL_AMT;
    
    @Column
    public Long FOREIGN_AMT;

    @Column
    public Date EFFECTIVE_DATE;
    
}
