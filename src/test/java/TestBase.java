import manager.ApplicationManager;
import org.example.Element;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestBase {
    protected WebDriver driver;
    protected final ApplicationManager appManager=new ApplicationManager();

    @BeforeEach
    public void setupPage() throws InterruptedException {
        appManager.init();
    }

    @AfterEach
    public void closePage() {
        appManager.close();
    }

    public void checkPageNavigation(Runnable runner, Element page,String expectedHeader)throws InterruptedException{
        runner.run();
        Assertions.assertEquals(page.getHeaderText(), expectedHeader);
        Thread.sleep(1000);
        page.clickBackButton();
        Assertions.assertEquals(appManager.getMainPage().getHeaderText(), "Neo ЖКХ");
    }
}
