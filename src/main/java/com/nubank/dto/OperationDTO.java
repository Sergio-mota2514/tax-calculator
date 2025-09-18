package com.nubank.dto;

import com.google.gson.annotations.SerializedName;

import java.math.BigDecimal;

public class OperationDTO {
    @SerializedName("operation")
    String operation;

    @SerializedName("unit-cost")
    BigDecimal unitCost;

    @SerializedName("quantity")
    int quantity;

    public OperationDTO() {
    }

    public OperationDTO(String operation, BigDecimal unitCost, int quantity) {
        this.operation = operation;
        this.unitCost = unitCost;
        this.quantity = quantity;
    }

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public BigDecimal getUnitCost() {
        return unitCost;
    }

    public void setUnitCost(BigDecimal unitCost) {
        this.unitCost = unitCost;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "OperationDTO{" +
                "operation='" + operation + '\'' +
                ", unitCost=" + unitCost +
                ", quantity=" + quantity +
                '}';
    }
}
