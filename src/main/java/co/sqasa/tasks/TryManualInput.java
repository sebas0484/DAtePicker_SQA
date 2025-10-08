package co.sqasa.tasks;

import co.sqasa.userinterfaces.DatepickerPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Switch;
import net.serenitybdd.screenplay.actions.Enter;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class TryManualInput implements Task {

    public static TryManualInput onDateField() {
        return instrumented(TryManualInput.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Switch.toFrame(DatepickerPage.IFRAME.resolveFor(actor)),
                Enter.theValue("12/12/2025").into(DatepickerPage.INPUT_DATE)
        );
    }
}

