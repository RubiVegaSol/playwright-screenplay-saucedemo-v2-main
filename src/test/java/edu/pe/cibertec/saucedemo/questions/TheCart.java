package edu.pe.cibertec.saucedemo.questions;

import edu.pe.cibertec.saucedemo.ui.CarritoPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.abilities.BrowseTheWebWithPlaywright;
import net.serenitybdd.screenplay.playwright.questions.Text;

import java.util.List;

public class TheCart {

    public static Question<String> itemCount() {
        return Text.of(Target.the("Cart badge")
                .locatedBy(CarritoPage.CART_BADGE));
    }

    public static Question<List<String>> itemNames() {
        return Question.about("the product names in the cart").answeredBy(actor ->
                BrowseTheWebWithPlaywright.as(actor)
                        .getCurrentPage()
                        .locator(CarritoPage.CART_ITEMS)
                        .allTextContents()
        );
    }

}