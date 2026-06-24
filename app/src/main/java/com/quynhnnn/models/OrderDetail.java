package com.quynhnnn.models;

import java.io.Serializable;


    public class OrderDetail implements Serializable {
        private String orderDetailId;
        private String orderId;
        private String productId;
        private int quantity;
        private double price;
        private String coupon;
        private double VAT;

        public OrderDetail() {
        }

        public OrderDetail(String orderDetailId, String productId, int quantity, double price, String coupon, double VAT) {
            this.orderDetailId = orderDetailId;
            this.orderId = orderId;
            this.productId = productId;
            this.quantity = quantity;
            this.price = price;
            this.coupon = coupon;
            this.VAT = VAT;
        }

        public String getOrderDetailId() {
            return orderDetailId;
        }

        public void setOrderDetailId(String orderDetailId) {
            this.orderDetailId = orderDetailId;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public String getProductId() {
            return productId;
        }

        public void setProductId(String productId) {
            this.productId = productId;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public String getCoupon() {
            return coupon;
        }

        public void setCoupon(String coupon) {
            this.coupon = coupon;
        }

        public double getVAT() {
            return VAT;
        }

        public void setVAT(double VAT) {
            this.VAT = VAT;
        }

        @Override
        public String toString() {
            return "OrderDetail{" +
                    "orderDetailId='" + orderDetailId + '\'' +
                    ", orderId='" + orderId + '\'' +
                    ", productId='" + productId + '\'' +
                    ", quantity=" + quantity +
                    ", price=" + price +
                    ", coupon='" + coupon + '\'' +
                    ", VAT=" + VAT +
                    '}';
        }
    }