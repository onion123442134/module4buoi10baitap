package com.example.shoppingcart.model;


import java.util.HashMap;
import java.util.Map;

public class Cart {
    private Map<Product, Integer> products = new HashMap<>();

    private boolean check(Product product){
        return products.keySet().stream()
                .anyMatch(p -> p.getId().equals(product.getId()));
    }

    private Product find(Product product){
        return products.keySet().stream()
                .filter(p -> p.getId().equals(product.getId()))
                .findFirst().orElse(null);
    }

    public void add(Product product){
        if(!check(product)){
            products.put(product, 1);
        } else {
            Product p = find(product);
            products.put(p, products.get(p) + 1);
        }
    }

    public void update(Product product, int quantity){
        Product p = find(product);
        if (quantity <= 0) products.remove(p);
        else products.put(p, quantity);
    }

    public void remove(Product product){
        Product p = find(product);
        products.remove(p);
    }

    public int countItem(){
        return products.size();
    }

    public int countTotal(){
        return products.values().stream().mapToInt(i -> i).sum();
    }

    public double getTotalPayment(){
        double total = 0;
        for (Map.Entry<Product, Integer> entry : products.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        return total;
    }

    public Map<Product, Integer> getProducts() {
        return products;
    }
}
