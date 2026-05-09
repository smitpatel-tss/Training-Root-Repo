package com.tss.streams;

public class Order {
    private int orderId;
    private String customerName;
    private String productCategory;
    private int quantity;
    private double pricePerUnit;
    private String status;

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getProductCategory() {
        return productCategory;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPricePerUnit() {
        return pricePerUnit;
    }

    public String getStatus() {
        return status;
    }

    public Order(int orderId, String customerName, String productCategory, int quantity, double pricePerUnit, String status) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.productCategory = productCategory;
        this.quantity = quantity;
        this.pricePerUnit = pricePerUnit;
        this.status = status;
    }

    @Override
    public String toString() {
        return "orderId= " + orderId +
                ", customerName= '" + customerName + '\'' +
                ", productCategory= '" + productCategory + '\'' +
                ", quantity= " + quantity +
                ", pricePerUnit= " + pricePerUnit +
                ", status= '" + status + '\'';
    }


}
