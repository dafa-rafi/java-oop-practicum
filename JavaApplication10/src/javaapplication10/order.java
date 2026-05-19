/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package javaapplication10;

/**
 *
 * @author acer
 */
public class order {
    private int OrderID;
    private Date OrderDate;
    private String OrderTime;
    private double OrderTotal;
    private double OrderMoney;
    private double OrderChange;
    
    private java.util.List<ORDERDetail> orderDetails;

    public order(int OrderID, Date OrderDate, String OrderTime, double OrderTotal, double OrderMoney, double OrderChange) {
        this.OrderID = OrderID;
        this.OrderDate = OrderDate;
        this.OrderTime = OrderTime;
        this.OrderTotal = OrderTotal;
        this.OrderMoney = OrderMoney;
        this.OrderChange = OrderChange;
    }
}
