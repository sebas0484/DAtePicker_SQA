package co.sqasa.tasks;

import co.sqasa.userinterfaces.BanistmoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class DownloadDocument implements Task {

    public static DownloadDocument ofPolicies() {
        return instrumented(DownloadDocument.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(BanistmoPage.BOTON_DESCARGAR_DOCUMENTO, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(BanistmoPage.BOTON_DESCARGAR_DOCUMENTO)
        );
    }
}
