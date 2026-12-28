package manager;

import lombok.Getter;
import org.example.HistoryPage;
import org.example.MainPage;
import org.example.PricePage;
import org.example.SendPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

@Getter
public class ApplicationManager {
    public WebDriver driver;
    public MainPage mainPage;
    public SendPage sendPage;
    public HistoryPage historyPage;
    public PricePage pricePage;

    public void init() throws InterruptedException{
        System.setProperty("webdriver.chrome.driver", "D:\\eduWebsiteTesting\\drivers\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.get("http://127.0.0.1:5500/index.html");
        mainPage=new MainPage(driver);
        sendPage=new SendPage(driver);
        historyPage=new HistoryPage(driver);
        pricePage=new PricePage(driver);
        Thread.sleep(1000);
    }

    public void close(){
        driver.quit();
    }
}
