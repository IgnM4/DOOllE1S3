package com.dqr.exps1s3.commands;

import com.dqr.exps1s3.controller.CartController;
import com.dqr.exps1s3.controller.ProductController;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Ejecuta una cola de comandos de carrito. */
public final class CartInvoker {
    private final List<CartCommand> queue = new ArrayList<>();

    public CartInvoker add(CartCommand cmd) {
        queue.add(Objects.requireNonNull(cmd));
        return this;
    }

    public void run(CartController cart, ProductController products) {
        for (CartCommand c : queue) c.Ejecutar(cart, products);
    }

    public List<CartCommand> commands() {
        return Collections.unmodifiableList(queue);
    }

    public void clear() { queue.clear(); }
}
