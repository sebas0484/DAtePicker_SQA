package co.sqasa.tasks;

import co.sqasa.userinterfaces.DatepickerPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Switch;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SelectDay implements Task {

    private final String day;
    private final boolean nextMonth;

    public SelectDay(String day, boolean nextMonth) {
        this.day = day;
        this.nextMonth = nextMonth;
    }

    public static SelectDay with(String day, boolean nextMonth) {
        return instrumented(SelectDay.class, day, nextMonth);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Switch.toFrame(DatepickerPage.IFRAME.resolveFor(actor))
        );

        actor.attemptsTo(
                Click.on(DatepickerPage.INPUT_DATE)
        );

        if (nextMonth) {
            actor.attemptsTo(
                    WaitUntil.the(DatepickerPage.NEXT_BUTTON, isVisible()).forNoMoreThan(10).seconds(),
                    Click.on(DatepickerPage.NEXT_BUTTON)
            );
        }

        actor.attemptsTo(
                WaitUntil.the(DatepickerPage.DAY(day), isVisible()).forNoMoreThan(10).seconds(),
                Click.on(DatepickerPage.DAY(day))
        );
    }
}

