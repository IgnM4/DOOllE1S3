package com.dqr.exps1s3.commands;

import com.dqr.exps1s3.controller.CartController;
import com.dqr.exps1s3.controller.ProductController;

public final class RemoveItemCommand implements CartCommand {
    private final String sku;

    public RemoveItemCommand(String sku) {
        this.sku = sku;
    }

    @Override
    public void Ejecutar(CartController cart, ProductController products) {
        cart.removeProduct(sku);
    }

    @Override
    public String name() {
        return "RemoveItem(sku=" + sku + ")";
    }
}
