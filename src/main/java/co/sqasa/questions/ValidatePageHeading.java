package co.sqasa.questions;

import co.sqasa.userinterfaces.BanistmoPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class ValidatePageHeading implements Question<String> {

    public static Question<String> heading() {
        return new ValidatePageHeading();
    }

    @Override
    public String answeredBy(Actor actor) {
        try {
            return Text.of(BanistmoPage.PAGE_HEADING).answeredBy(actor);
        } catch (Exception e) {
            return "";
        }
    }
}
