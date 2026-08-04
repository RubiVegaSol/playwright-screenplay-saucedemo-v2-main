package edu.pe.cibertec.saucedemo.ui;

public class CarritoPage {

    // Selector del globo contador en el carrito
    public static final String CART_BADGE = ".shopping_cart_badge";

    // Selectores para validar si un producto está presente en la lista
    public static final String CART_ITEMS = ".inventory_item_name";

    // Genera dinámicamente el selector del botón agregar según el nombre del producto
    public static String botonAgregar(String productName) {
        String formattedName = productName.toLowerCase().replace(" ", "-");
        return "[data-test='add-to-cart-" + formattedName + "']";
    }

    // Genera dinámicamente el selector del botón eliminar según el nombre del producto
    public static String botonEliminar(String productName) {
        String formattedName = productName.toLowerCase().replace(" ", "-");
        return "[data-test='remove-" + formattedName + "']";
    }
}