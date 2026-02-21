package co.sqasa.tasks;

import co.sqasa.userinterfaces.BanistmoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class NavigateBanistmoMenu implements Task {

    private final String menuOption;

    public NavigateBanistmoMenu(String menuOption) {
        this.menuOption = menuOption;
    }

    public static NavigateBanistmoMenu to(String menuOption) {
        return instrumented(NavigateBanistmoMenu.class, menuOption);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        // Improved sequence: click Acerca de -> wait for Información Corporativa -> click -> wait for Quiénes somos -> click
        
            // Click 'Acerca de' first (may open menu)
            actor.attemptsTo(Click.on(BanistmoPage.MENU_ACERCA_DE_NOSOTROS));

            // Wait a bit for sub-menu to appear, then click Información Corporativa
            actor.attemptsTo(WaitUntil.the(BanistmoPage.OPCION_INFORMACION_CORPORATIVA, isVisible()).forNoMoreThan(10).seconds(),
                    Click.on(BanistmoPage.OPCION_INFORMACION_CORPORATIVA));

            // After that click the Quiénes somos option (navigation changed to landing 'Quiénes somos')
            actor.attemptsTo(WaitUntil.the(BanistmoPage.OPCION_QUIENES_SOMOS, isVisible()).forNoMoreThan(10).seconds(),
                    Click.on(BanistmoPage.OPCION_QUIENES_SOMOS));
    
    }
}
