package com.adepetris.vacationbooking.services;

public interface CheckoutService {

    PurchaseResponse placeOrder(PurchaseData purchaseData);
}
