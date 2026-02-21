package co.sqasa.tasks;

import co.sqasa.userinterfaces.BanistmoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class OpenBanistmoPage implements Task {

    public static OpenBanistmoPage on() {
        return instrumented(OpenBanistmoPage.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url(BanistmoPage.URL),
                MaximizeBrowserWindow.now(),
                co.sqasa.tasks.DismissPrivacyNotice.ifPresent()
        );
    }
}
