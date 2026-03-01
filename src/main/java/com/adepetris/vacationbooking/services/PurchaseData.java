package com.adepetris.vacationbooking.services;

import com.adepetris.vacationbooking.entities.Cart;
import com.adepetris.vacationbooking.entities.CartItem;
import com.adepetris.vacationbooking.entities.Customer;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PurchaseData {
    private Customer customer;
    private Cart cart;
    private Set<CartItem> cartItems;
}
