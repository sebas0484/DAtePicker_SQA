package co.sqasa.questions;

import co.sqasa.userinterfaces.DatepickerPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.questions.Attribute;
import net.serenitybdd.screenplay.questions.Value;

public class ValidateField {

    public static Question<String> value() {
        return actor -> Value.of(DatepickerPage.INPUT_DATE).answeredBy(actor);
    }

    public static Question<Boolean> isEditable() {
        return actor -> {
            String readonly = Attribute.of(DatepickerPage.INPUT_DATE)
                    .named("readonly")
                    .answeredBy(actor);
            return readonly == null || readonly.isEmpty();
        };
    }
}
