package co.sqasa.stepdefinitions;

import co.sqasa.questions.ValidateField;
import co.sqasa.tasks.OpenThePage;
import co.sqasa.tasks.SelectDay;
import co.sqasa.tasks.TryManualInput;
import io.cucumber.java.Before;
import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static net.serenitybdd.screenplay.GivenWhenThen.*;
import static org.hamcrest.Matchers.*;

public class DatepickerStepDefinitions {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Dado("el usuario abre la página principal del Datepicker")
    public void abrirPaginaPrincipal() {
        OnStage.theActorCalled("Usuario").wasAbleTo(OpenThePage.on());
    }

    @Cuando("selecciona el día {string} del mes actual")
    public void seleccionaDiaMesActual(String dia) {
        OnStage.theActorInTheSpotlight().attemptsTo(SelectDay.with(dia, false));
    }

    @Cuando("selecciona el día {string} del mes siguiente")
    public void seleccionaDiaMesSiguiente(String dia) {
        OnStage.theActorInTheSpotlight().attemptsTo(SelectDay.with(dia, true));
    }

    @Entonces("el campo de fecha debe mostrar la fecha seleccionada correctamente")
    public void validarFechaSeleccionada() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(ValidateField.value(), not(isEmptyOrNullString()))
        );
    }

    @Cuando("intenta escribir manualmente una fecha en el campo de texto")
    public void intentaEscribirManual() {
        OnStage.theActorInTheSpotlight().attemptsTo(TryManualInput.onDateField());
    }

    @Entonces("el campo de fecha debería permitir edición manual")
    public void validarCampoEditable() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(ValidateField.isEditable(), equalTo(true))
        );
    }
}

