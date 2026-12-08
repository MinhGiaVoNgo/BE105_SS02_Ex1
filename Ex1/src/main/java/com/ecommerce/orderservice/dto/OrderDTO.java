package com.ecommerce.orderservice.dto;

import java.math.BigDecimal;

public class OrderDTO {

    private Long id;
    private String orderCode;
    private BigDecimal totalAmount;
    private String status;

    public OrderDTO() {
    }

    public OrderDTO(Long id, String orderCode, BigDecimal totalAmount, String status) {
        this.id = id;
        this.orderCode = orderCode;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOrderCode() {
        return orderCode;
    }

    public void setOrderCode(String orderCode) {
        this.orderCode = orderCode;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
