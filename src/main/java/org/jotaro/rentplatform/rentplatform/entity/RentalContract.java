package org.jotaro.rentplatform.rentplatform.entity;

import jakarta.persistence.*;

import javax.annotation.processing.Generated;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
public class RentalContract {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "rental_request_id")
    private RentalRequest rentalRequest;

    private BigDecimal monthlyPrice;
    private BigDecimal deposit;
    private LocalDate startDate;
    private LocalDate endDate;
    private int paymentDay;

    private boolean ownerConfirmed;
    private boolean tenantConfirmed;

    public RentalContract() {
    }

    public Long getId() {
        return id;
    }

    public BigDecimal getMonthlyPrice() {
        return monthlyPrice;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public BigDecimal getDeposit() {
        return deposit;
    }

    public int getPaymentDay() {
        return paymentDay;
    }

    public RentalRequest getRentalRequest() {
        return rentalRequest;
    }

    public void setMonthlyPrice(BigDecimal monthlyPrice) {
        this.monthlyPrice = monthlyPrice;
    }

    public void setDeposit(BigDecimal deposit) {
        this.deposit = deposit;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public void setPaymentDay(int paymentDay) {
        this.paymentDay = paymentDay;
    }

    public void setOwnerConfirmed(boolean ownerConfirmed) {
        this.ownerConfirmed = ownerConfirmed;
    }

    public void setTenantConfirmed(boolean tenantConfirmed) {
        this.tenantConfirmed = tenantConfirmed;
    }

    public void setRentalRequest(RentalRequest rentalRequest) {
        this.rentalRequest = rentalRequest;
    }


}
