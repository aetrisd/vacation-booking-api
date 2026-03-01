package com.adepetris.vacationbooking.controllers;

import com.adepetris.vacationbooking.services.CheckoutService;
import com.adepetris.vacationbooking.services.PurchaseData;
import com.adepetris.vacationbooking.services.PurchaseResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("http://localhost:4200")
@RestController
@RequestMapping("/api/checkout")
public class CheckoutController {
    @Autowired
    private CheckoutService checkoutService;

    @PostMapping("/purchase")
    public PurchaseResponse placeOrder(@RequestBody PurchaseData purchaseData){
        return checkoutService.placeOrder(purchaseData);
    }
}
