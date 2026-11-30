package playwright;

import com.microsoft.playwright.*;
import com.microsoft.playwright.Mouse.ClickOptions;
import com.microsoft.playwright.options.KeyboardModifier;
import com.microsoft.playwright.options.MouseButton;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Locale;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Playwright_Topic_34_Actions {
    WebDriver driver;
    Browser browser;
    Page page;
    Playwright playwright;
    @BeforeClass
    public void beforeClass(){
        playwright = Playwright.create();
        browser = playwright.firefox().launch(new BrowserType.LaunchOptions()
                .setHeadless(false)
                .setSlowMo(1000));
        page = browser.newPage();
    }
    @Test
    public void TC_01_Hover() {
        page.navigate("https://automationfc.github.io/jquery-tooltip/");
        page.locator("input#age").hover();
        assertThat(page.locator("div.ui-tooltip-content")).isVisible();
        assertThat(page.locator("div.ui-tooltip-content"))
                .hasText("We ask for your age only for statistical purposes.");
    }
    @Test
    public void TC_02_Hover() {
        page.navigate("https://www.telerik.com/support/demos");
        page.locator("button:has-text('All Products')").hover();
        page.locator("a:has-text('Test Studio')").click();
        assertThat(page.locator("h2:has-text('Automated Testing That Just Works')")).isVisible();
    }
    @Test
    public void TC_03_HoverAndHold() {
        page.navigate("https://automationfc.github.io/jquery-selectable/");
        List<Locator> lst = page.locator("li.ui-state-default").all();
//        Locator i = page.locator("li.ui-state-default");
//        i.nth(8).hover(); page.mouse().down(); i.nth(13).hover(); page.mouse().up();
        lst.get(12).hover();page.mouse().down();lst.get(19).hover();page.mouse().up();
        assertThat(page.locator("li.ui-selected")).hasCount(8);
    }
    @Test
    public void TC_04_HoverAndHold_RandDom() {
        page.navigate("https://automationfc.github.io/jquery-selectable/");
        Locator i = page.locator("li.ui-state-default");
//
        page.keyboard().down("Control");
        //i.nth(1).click();i.nth(3).click();
        int[] lstChoose = new int[]{1,3,4,7,9};
        for(int j:lstChoose){
            i.nth(j).click();
        }
        page.keyboard().up("Control");
//        Locator.ClickOptions ctrlClick = new Locator.ClickOptions().setModifiers(List.of(KeyboardModifier.CONTROLORMETA)); // gia lap crtl click trn tat ca he dieu hanh
//        i.nth(1).click(ctrlClick);
        assertThat(page.locator("li.ui-selected")).hasCount(5);
    } @Test
    public void TC_05_DoubleClick() {
        page.navigate("https://automationfc.github.io/basic-form/index.html");
        page.locator("button:has-text('Double click me')").dblclick();
        assertThat(page.locator("#demo")).hasText("Hello Automation Guys!");
    }
    @Test
    public void TC_06_jQueryRightClick() {
        page.navigate("https://swisnl.github.io/jQuery-contextMenu/demo.html");

        page.locator("span:has-text('right click me')")
                .click(new Locator.ClickOptions().setButton(MouseButton.RIGHT)); // click chuot phai
        // Verify
        assertThat(page.locator(":text-is('Quit')")).isVisible();
        page.locator("li.context-menu-icon-quit").hover();
        assertThat(page.locator("li.context-menu-icon-quit.context-menu-visible.context-menu-hover"))
                .isVisible();
        // Xu ly alert
        page.onceDialog(dialog -> {
            dialog.accept();
        });
        page.locator("li.context-menu-icon-quit").click();
        assertThat(page.locator("li.context-menu-icon-quit.context-menu-visible.context-menu-hover"))
                .not()
                .isVisible();
    }
    @Test
    public void TC_07_DragandDropHTML4() {
        page.navigate("https://automationfc.github.io/kendo-drag-drop/");
        Locator source,target;
        source = page.locator("div#draggable");
        target = page.locator("div#droptarget");
        assertThat(target).hasText("Drag the small circle here.");
        source.dragTo(target);
        assertThat(target).hasText("You did great!");
        assertThat(target).hasCSS("background-color","#rgb(3, 169, 244)");
    }
    @Test
    public void TC_08_DragandDropHTML5() {
        page.navigate("https://automationfc.github.io/drag-drop-html5/");
        Locator source,target;
        source = page.locator("div#column-a");
        target = page.locator("div#column-b");
        source.dragTo(target);
        assertThat(page.locator("div#column-a>header")).hasText("B");
        assertThat(page.locator("div#column-b>header")).hasText("A");
    }
    @AfterClass
    public void afterClass(){                                                                                              
        browser.close();
        playwright.close();
    }
}