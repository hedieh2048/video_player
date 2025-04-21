package com.example.demo1.model.account;

public enum SubscriptionPlans {
    BRONZE(30 , 5) , SLIVER(60 , 9) , GOLD(180 , 14);
    final private int days;
    final private int price;
    SubscriptionPlans(int days , int price){
        this.days=days;
        this.price=price;
    }
    public int getDays() {
        return days;
    }

    public int getPrice() {
        return price;
    }
}
