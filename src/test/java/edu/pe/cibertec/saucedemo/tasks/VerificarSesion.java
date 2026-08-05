package edu.pe.cibertec.saucedemo.tasks;

import com.microsoft.playwright.Page;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.abilities.BrowseTheWebWithPlaywright;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class VerificarSesion {

    public static Performable esActiva() {
        return Task.where("{0} verifies active session using Playwright assertions", actor -> {
            Page page = BrowseTheWebWithPlaywright.as(actor).getCurrentPage();
            assertThat(page.locator(".inventory_list")).isVisible();
            assertThat(page.locator(".title")).containsText("Products");
        });
    }
}