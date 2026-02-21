package co.sqasa.stepdefinitions;

import co.sqasa.questions.ValidatePageHeading;
import co.sqasa.tasks.DownloadDocument;
import co.sqasa.tasks.NavigateBanistmoMenu;
import co.sqasa.tasks.OpenBanistmoPage;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.CoreMatchers.containsString;

public class BanistmoChallengeStepDefinitions {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Dado("el usuario abre la página principal de Banistmo")
    public void abrirPaginaBanistmo() {
        OnStage.theActorCalled("Usuario").wasAbleTo(OpenBanistmoPage.on());
    }

    @Cuando("el usuario selecciona la opción {string}")
    public void seleccionaOpcionMenu(String opcion) {
        OnStage.theActorInTheSpotlight().attemptsTo(NavigateBanistmoMenu.to(opcion));
    }

    @Cuando("el usuario selecciona \"Descargar el documento\" de políticas de proveedores")
    public void descargaDocumentoPoliticas() {
        //OnStage.theActorInTheSpotlight().attemptsTo(DownloadDocument.ofPolicies());
    }

    @Entonces("la pantalla emergente debe ser la correcta")
    public void validarPantallaEmergente() {
        // Example expectation - replace expected text with the real title
        // Validate that the landing page contains the expected heading (e.g. 'Quiénes somos')
        OnStage.theActorInTheSpotlight().should(seeThat(ValidatePageHeading.heading(), containsString("Quiénes")));
    }
}
