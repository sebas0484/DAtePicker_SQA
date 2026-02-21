package co.sqasa.tasks;

import co.sqasa.userinterfaces.BanistmoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class DismissPrivacyNotice implements Task {

    public static DismissPrivacyNotice ifPresent() {
        return instrumented(DismissPrivacyNotice.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        try {
            // Wait directly for the accept button (aria-label="Entendido") and click if visible
            actor.attemptsTo(
                    WaitUntil.the(BanistmoPage.PRIVACY_ACCEPT_BUTTON, isVisible()).forNoMoreThan(7).seconds(),
                    Click.on(BanistmoPage.PRIVACY_ACCEPT_BUTTON)
            );
        } catch (Exception e) {
            // If no banner/button found or click fails, ignore and continue
        }
    }
}
