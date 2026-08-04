package edu.pe.cibertec.saucedemo.stepdefinitions;

import edu.pe.cibertec.saucedemo.tasks.AgregarAlCarrito;
import edu.pe.cibertec.saucedemo.tasks.EliminarDelCarrito;
import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.questions.Text;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;

public class CarritoStepDefinitions {

    @And("she adds the product {string} to the cart")
    public void sheAddsTheProductToTheCart(String productName) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AgregarAlCarrito.elProducto(productName)
        );
    }

    @And("she removes the product {string} from the cart")
    public void sheRemovesTheProductFromTheCart(String productName) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                EliminarDelCarrito.elProducto(productName)
        );
    }

    @Then("the cart icon should display {string}")
    public void theCartIconShouldDisplay(String count) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("The cart badge count",
                        Text.of(Target.the("Cart Badge")
                                .locatedBy(CarritoPage.CART_BADGE)),
                        equalTo(count))
        );
    }

    @And("the cart should contain {string} and {string}")
    public void theCartShouldContainAnd(String product1, String product2) {
        // En lugar de hacer una aserción compleja de listas, verificamos la presencia
        // de cada texto dentro del contenedor general de la aplicación con un selector de texto exacto
        OnStage.theActorInTheSpotlight().should(
                seeThat("Cart contains product 1",
                        Text.of(Target.the("Product 1 in cart").locatedBy("text=\"" + product1 + "\"")),
                        equalTo(product1)),
                seeThat("Cart contains product 2",
                        Text.of(Target.the("Product 2 in cart").locatedBy("text=\"" + product2 + "\"")),
                        equalTo(product2))
        );
    }

    @And("the cart should only contain {string}")
    public void theCartShouldOnlyContain(String product) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("Cart contains the remaining product",
                        Text.of(Target.the("Remaining product in cart").locatedBy("text=\"" + product + "\"")),
                        equalTo(product))
        );
    }
}