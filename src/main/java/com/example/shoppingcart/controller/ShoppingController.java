package com.example.shoppingcart.controller;

import com.example.shoppingcart.model.Cart;
import com.example.shoppingcart.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.ModelAndView;

@Controller
@SessionAttributes("cart")
public class ShoppingController {

    // inject service as a field so handler methods can use it
    @Autowired
    private IProductService productService;

    @GetMapping("/shopping-cart")
    public ModelAndView cart(@SessionAttribute("cart") Cart cart){
        return new ModelAndView("cart", "cart", cart);
    }

    @GetMapping("/update/{id}")
    public String update(@PathVariable Long id,
                         @RequestParam int quantity,
                         @SessionAttribute("cart") Cart cart){

        productService.findById(id).ifPresent(p -> cart.update(p, quantity));
        return "redirect:/shopping-cart";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id,
                         @SessionAttribute("cart") Cart cart){
        productService.findById(id).ifPresent(cart::remove);
        return "redirect:/shopping-cart";
    }

    @GetMapping("/checkout")
    public String checkout(@SessionAttribute("cart") Cart cart, SessionStatus status){
        if (cart != null && cart.getProducts() != null) {
            cart.getProducts().clear();
        }
        status.setComplete();
        return "redirect:/shop";
    }
}