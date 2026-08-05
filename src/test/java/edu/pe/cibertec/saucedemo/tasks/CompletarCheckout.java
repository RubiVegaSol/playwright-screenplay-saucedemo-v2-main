package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.CheckoutPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.interactions.Click;
import net.serenitybdd.screenplay.playwright.interactions.Enter;

public class CompletarCheckout {

    public static Performable conDatos(String firstName, String lastName, String postalCode) {
        return Task.where("{0} completes the checkout process with details",
                // Navegamos al carrito y luego al checkout
                Click.on(Target.the("Cart Link").locatedBy(CheckoutPage.CART_LINK)),
                Click.on(Target.the("Checkout Button").locatedBy(CheckoutPage.CHECKOUT_BUTTON)),

                // Llenamos el formulario de envío
                Enter.theValue(firstName).into(Target.the("First Name").locatedBy(CheckoutPage.FIRST_NAME_INPUT)),
                Enter.theValue(lastName).into(Target.the("Last Name").locatedBy(CheckoutPage.LAST_NAME_INPUT)),
                Enter.theValue(postalCode).into(Target.the("Postal Code").locatedBy(CheckoutPage.POSTAL_CODE_INPUT)),

                // Continuamos a la pantalla de resumen
                Click.on(Target.the("Continue Button").locatedBy(CheckoutPage.CONTINUE_BUTTON))
        );
    }
}