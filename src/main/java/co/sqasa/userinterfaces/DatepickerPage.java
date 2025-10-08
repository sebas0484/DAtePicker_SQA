package co.sqasa.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class DatepickerPage {

    public static final Target IFRAME = Target.the("iframe del datepicker")
            .located(By.cssSelector(".demo-frame"));

    public static final Target INPUT_DATE = Target.the("campo de selección de fecha")
            .located(By.id("datepicker"));

    public static final Target NEXT_BUTTON = Target.the("botón del mes siguiente")
            .located(By.cssSelector(".ui-datepicker-next"));

    public static Target DAY(String day) {
        return Target.the("día del calendario")
                .located(By.xpath("//a[@class='ui-state-default' and text()='" + day + "']"));
    }
}

