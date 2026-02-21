package co.sqasa.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class MaximizeBrowserWindow implements Task {

    public static MaximizeBrowserWindow now() {
        return instrumented(MaximizeBrowserWindow.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        int attempts = 0;
        while (attempts < 5) {
            try {
                WebDriver driver = BrowseTheWeb.as(actor).getDriver();
                if (driver != null) {
                    driver.manage().window().maximize();
                    return;
                }
            } catch (Exception e) {
                // ignore and retry
            }
            attempts++;
            try {
                Thread.sleep(500);
            } catch (InterruptedException ignored) {
            }
        }
    }
}
