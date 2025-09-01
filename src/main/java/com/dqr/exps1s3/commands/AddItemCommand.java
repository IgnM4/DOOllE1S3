package com.dqr.exps1s3.commands;

import com.dqr.exps1s3.controller.CartController;
import com.dqr.exps1s3.controller.ProductController;
import com.dqr.exps1s3.model.Product;

public final class AddItemCommand implements CartCommand {
    private final String sku;
    private final int quantity;

    public AddItemCommand(String sku, int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("quantity > 0");
        this.sku = sku;
        this.quantity = quantity;
    }

    @Override
    public void Ejecutar(CartController cart, ProductController products) {
        Product p = products.findBySku(sku);
        cart.addProduct(p, quantity);
    }

    @Override
    public String name() {
        return "AddItem(sku=" + sku + ", qty=" + quantity + ")";
    }
}
