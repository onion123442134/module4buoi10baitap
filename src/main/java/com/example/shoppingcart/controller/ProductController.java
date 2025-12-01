package com.example.shoppingcart.controller;

import com.example.shoppingcart.model.Cart;
import com.example.shoppingcart.model.Product;
import com.example.shoppingcart.service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.Optional;

@Controller
@SessionAttributes("cart")
public class ProductController {

    @Autowired
    private IProductService productService;

    @ModelAttribute("cart")
    public Cart setupCart() {
        return new Cart();
    }

    @GetMapping("/shop")
    public ModelAndView shop() {
        return new ModelAndView("shop", "products", productService.findAll());
    }

    @GetMapping("/product/{id}")
    public ModelAndView detail(@PathVariable Long id) {
        return productService.findById(id)
                .map(p -> new ModelAndView("detail", "product", p))
                .orElse(new ModelAndView("error_404"));
    }

    @GetMapping("/add/{id}")
    public String add(@PathVariable Long id,
                      @RequestParam String action,
                      @SessionAttribute("cart") Cart cart) {

        productService.findById(id).ifPresent(cart::add);

        if(action.equals("show")) return "redirect:/shopping-cart";
        return "redirect:/shop";
    }
}