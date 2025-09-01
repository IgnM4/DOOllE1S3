package com.dqr.exps1s3.commands;

import com.dqr.exps1s3.controller.CartController;
import com.dqr.exps1s3.controller.ProductController;

/** Comando para acciones sobre el carrito (agregar/quitar). */
public interface CartCommand {
    /** Ejecuta la acción usando los controladores existentes (MVC). */
    void Ejecutar(CartController cart, ProductController products);

    /** Nombre legible del comando (para logs/CLI). */
    String name();
}
