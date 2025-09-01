package com.dqr.exps1s3.cli;

import com.dqr.exps1s3.controller.CartController;
import com.dqr.exps1s3.controller.DiscountController;
import com.dqr.exps1s3.controller.ProductController;
import com.dqr.exps1s3.model.Order;
import com.dqr.exps1s3.model.User;
// Disponibles para que el menú invoque Commands cuando el usuario actúe
import com.dqr.exps1s3.commands.*;

public final class CliApp {
    public static void main(String[] args) {
        // Controladores base
        ProductController pc = new ProductController();
        pc.seedDemoProducts();

        DiscountController dc = new DiscountController();
        dc.registerSimpleCodes();

        // Pedido y carrito (vacíos por defecto)
        User u = new User("U1", "Cliente CLI", "cli@example.com");
        Order order = new Order("O1", u);
        CartController cc = new CartController(order);

        // Sin precarga del carrito. El menú usará Commands según las elecciones del usuario.
        ConsoleMenu menu = new ConsoleMenu(pc, cc, dc, order);
        menu.start();
    }
}
