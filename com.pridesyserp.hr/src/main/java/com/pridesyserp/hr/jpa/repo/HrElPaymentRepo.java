package com.pridesyserp.hr.jpa.repo;

import com.pridesyserp.hr.jpa.entity.HrElPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
public interface HrElPaymentRepo extends JpaRepository<HrElPayment, Long>{ 

    @Modifying
    @Query(value = "UPDATE HR_EL_PAYMENT\n"
            + "   SET PERDAY_SALARY = :PERDAY_SALARY,\n"
            + "       EL_AMOUNT = :EL_AMOUNT,\n"
            + "       DED_AMOUNT = :DED_AMOUNT,\n"
            + "       TOTAL_PAY = :TOTAL_PAY\n"
            + " WHERE EL_PAYMENT_NO = :EL_PAYMENT_NO", nativeQuery = true)
    public void update(@Param("EL_PAYMENT_NO") Long elPaymentNo,@Param("EL_AMOUNT") Double elAmount
         ,@Param("PERDAY_SALARY") Double perDaySalary,   @Param("DED_AMOUNT") Double dedAmount,  @Param("TOTAL_PAY") Double totalPay);
    
     @Modifying
    @Query(value = "DELETE FROM HR_EL_PAYMENT  WHERE EL_PAYMENT_NO=:EL_PAYMENT_NO", nativeQuery = true)
    public void deleteByPk(@Param("EL_PAYMENT_NO") Long paymentNo);
}
