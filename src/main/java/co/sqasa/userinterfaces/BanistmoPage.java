package co.sqasa.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class BanistmoPage {

    public static final String URL = "https://www.banistmo.com/wps/portal/banistmo/personas/";

    // NOTE: Selectors below are placeholders. Replace with real locators after inspecting the site.
    // Updated selectors based on provided HTML snippets
    public static final Target MENU_ACERCA_DE_NOSOTROS = Target.the("Acerca de").located(By.xpath("//span[contains(normalize-space(.),'Acerca de')]") );
    public static final Target OPCION_INFORMACION_CORPORATIVA = Target.the("Información Corporativa button").located(By.xpath("//button[@aria-label='Abrir menú de navegación' and contains(normalize-space(.),'Información Corporativa')]") );
    public static final Target OPCION_QUIENES_SOMOS = Target.the("Quiénes somos").located(By.xpath("//span[contains(normalize-space(.),'Quiénes somos') or contains(normalize-space(.),'Quienes somos')]") );
    public static final Target OPCION_PROVEEDORES = Target.the("Proveedores").located(By.xpath("//a[contains(text(),'Proveedores')]") );
    public static final Target BOTON_DESCARGAR_DOCUMENTO = Target.the("Descargar documento políticas proveedores").located(By.xpath("//a[contains(text(),'Políticas de tratamiento') or contains(text(),'Descargar')]") );
    public static final Target POPUP_TITLE = Target.the("Popup title").located(By.cssSelector(".modal-title, .dialog-title, h1"));
    // Page heading to validate landing pages like 'Quiénes somos'
    public static final Target PAGE_HEADING = Target.the("Page heading").located(By.xpath("//h1 | //h2 | //h3"));
    
    // Privacy / cookie banner - placeholders, updated to match the site 'Entendido' button
    public static final Target PRIVACY_BANNER = Target.the("Privacy banner").located(By.cssSelector(".cmp-consent, .cookie-consent, #onetrust-banner-sdk, .ml-bandstrip-flexible__container"));
    // Button with aria-label="Entendido" or inner text 'Entendido'
    public static final Target PRIVACY_ACCEPT_BUTTON = Target.the("Accept privacy button").located(By.xpath("//button[@aria-label='Entendido' or .//span[text()='Entendido']]") );

}
