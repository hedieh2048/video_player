package com.example.demo1.model.account;

import java.util.Date;

public class PremiumUser extends User{
    private SubscriptionPlans subscriptionPlan;

    private Date endSubscription;
    public PremiumUser(String username, String password, String fullName, String email, String phoneNumber, String profileCover, SubscriptionPlans subscriptionPlan){
        super(username , password , fullName , email , phoneNumber , profileCover);
        this.subscriptionPlan = subscriptionPlan;
        Date now = new Date();
        endSubscription = new Date(now.getTime() + ((long) subscriptionPlan.getDays() * 24 * 60 * 60 * 1000 ));

    }
    public PremiumUser(User user, SubscriptionPlans subscriptionPlan){
        super(user.getUsername() , user.getPassword() , user.getFullName() , user.getEmail() , user.getPhoneNumber() , user.getProfileCover() , user.getCode() , user.getCredit(), user.getPlaylists() , user.getChannel() , user.getSubscriptions() , user.getFavoriteCategories());
        this.subscriptionPlan = subscriptionPlan;
        Date now = new Date();
        endSubscription = new Date(now.getTime() + ((long) subscriptionPlan.getDays() * 24 * 60 * 60 * 1000 ));
    }

    public Date getEndSubscription() {
        return endSubscription;
    }

    public void setEndSubscription(Date endSubscription) {
        this.endSubscription = endSubscription;
    }

    public SubscriptionPlans getSubscriptionPlan() {
        return subscriptionPlan;
    }

    public void setSubscriptionPlan(SubscriptionPlans subscriptionPlan) {
        this.subscriptionPlan = subscriptionPlan;
        Date now = new Date();
        endSubscription = new Date(now.getTime() + ((long) subscriptionPlan.getDays() * 24 * 60 * 60 * 1000 ));
    }
}
