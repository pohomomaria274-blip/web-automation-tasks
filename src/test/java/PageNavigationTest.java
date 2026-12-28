import org.example.MainPage;
import org.example.SendPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

public class PageNavigationTest extends TestBase{

    @Test
    public void FromMainToSendAndBack () throws InterruptedException {
        checkPageNavigation(()->appManager.getMainPage().clickSend(), appManager.getSendPage(),"Передача показаний");
         }


    @Test
    public void FromMainToHistoryAndBack () throws InterruptedException {
        checkPageNavigation(()->appManager.getMainPage().clickHistory(), appManager.getHistoryPage(),"История показаний");

    }
    @Test
    public void FromMainToPriceAndBack () throws InterruptedException {
        checkPageNavigation(()->appManager.getMainPage().clickPrice(), appManager.getPricePage(),"Справочник стоимости услуг");

    }

}
