package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.CheckoutPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.questions.Text;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

public class VerificarResumen {

    // Usamos containsString porque la etiqueta original dice "Item total: $37.99"
    public static Performable delPedido(String totalEsperado) {
        return Task.where("{0} verifies order summary shows " + totalEsperado,
                actor -> actor.should(
                        seeThat("Item total summary",
                                Text.of(Target.the("Item total label").locatedBy(CheckoutPage.ITEM_TOTAL_LABEL)),
                                containsString(totalEsperado))
                )
        );
    }
}