package edu.pe.cibertec.saucedemo.stepdefinitions;

import edu.pe.cibertec.saucedemo.tasks.CompletarCheckout;
import edu.pe.cibertec.saucedemo.tasks.VerificarResumen;
import edu.pe.cibertec.saucedemo.ui.CheckoutPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.interactions.Click;
import net.serenitybdd.screenplay.playwright.questions.Text;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;

public class CheckoutStepDefinitions {

    @And("she proceeds to checkout with first name {string}, last name {string} and postal code {string}")
    public void sheProceedsToCheckoutWithDetails(String firstName, String lastName, String postalCode) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                CompletarCheckout.conDatos(firstName, lastName, postalCode)
        );
    }

    @And("she verifies the order summary shows item total {string}")
    public void sheVerifiesTheOrderSummaryShowsItemTotal(String itemTotal) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                VerificarResumen.delPedido(itemTotal)
        );
    }

    @And("she completes the order")
    public void sheCompletesTheOrder() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(Target.the("Finish Button").locatedBy(CheckoutPage.FINISH_BUTTON))
        );
    }

    @Then("she should see the confirmation message {string}")
    public void sheShouldSeeTheConfirmationMessage(String message) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("Order confirmation message",
                        Text.of(Target.the("Confirmation Header").locatedBy(CheckoutPage.CONFIRMATION_MESSAGE)),
                        equalTo(message))
        );
    }

    @Then("she should see the error message {string}")
    public void sheShouldSeeTheErrorMessage(String errorMessage) {
        OnStage.theActorInTheSpotlight().should(
                seeThat("Checkout error message",
                        Text.of(Target.the("Error Label").locatedBy(CheckoutPage.ERROR_MESSAGE)),
                        equalTo(errorMessage))
        );
    }

    @And("the checkout form should remain visible")
    public void theCheckoutFormShouldRemainVisible() {
        OnStage.theActorInTheSpotlight().should(
                seeThat("Checkout form visibility",
                        actor -> Target.the("Checkout Form")
                                .locatedBy(CheckoutPage.CHECKOUT_INFO_FORM)
                                .isVisibleFor(actor),
                        is(true))
        );
    }
}