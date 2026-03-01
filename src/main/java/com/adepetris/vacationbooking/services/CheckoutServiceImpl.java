package com.adepetris.vacationbooking.services;

import com.adepetris.vacationbooking.dao.CartItemRepository;
import com.adepetris.vacationbooking.dao.CartRepository;
import com.adepetris.vacationbooking.entities.Cart;
import com.adepetris.vacationbooking.entities.CartItem;
import com.adepetris.vacationbooking.entities.OrderStatus;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Service
public class CheckoutServiceImpl implements CheckoutService{

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;


    @Override
    @Transactional
    public PurchaseResponse placeOrder(PurchaseData purchaseData) {
        Cart purchase = purchaseData.getCart();
        if (purchaseData.getCartItems().isEmpty()){
            return new PurchaseResponse("Empty Cart");
        }

        purchase.setCartItems(new HashSet<>());
        purchase.getCartItems().addAll(purchaseData.getCartItems());
        purchase.getCartItems().forEach(data -> data.setCart(purchase));

        purchase.setStatus(OrderStatus.ordered);
        purchase.setOrder_tracking_number(UUID.randomUUID().toString());

        cartRepository.save(purchase);
        cartItemRepository.saveAll(purchase.getCartItems());

        return new PurchaseResponse(purchase.getOrder_tracking_number());
    }
}
