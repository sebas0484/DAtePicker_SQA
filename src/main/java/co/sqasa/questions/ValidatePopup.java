package co.sqasa.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import co.sqasa.userinterfaces.BanistmoPage;

public class ValidatePopup implements Question<String> {

    public ValidatePopup() { }

    public static Question<String> title() {
        return new ValidatePopup();
    }

    @Override
    public String answeredBy(Actor actor) {
        try {
            return Text.of(BanistmoPage.POPUP_TITLE).answeredBy(actor);
        } catch (Exception e) {
            return "";
        }
    }
}
