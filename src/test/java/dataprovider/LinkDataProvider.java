package dataprovider;

import base.BaseTest;
import org.openqa.selenium.*;
import org.testng.annotations.*;

import java.util.ArrayList;
import java.util.List;

public class LinkDataProvider extends BaseTest {

    @DataProvider(name="allLinks" , parallel = true)
    public static Object[][] getLinks(){
        List<WebElement> links=driver.findElements(By.tagName("a"));
        List<Object[]> data=new ArrayList<Object[]>();
        for(WebElement link:links){
            String href=link.getAttribute("href");
            if(href!=null && !href.isBlank() && href.startsWith("http")){
                data.add(new Object[]{href});
            }
        }
        return data.toArray(new Object[0][0]);

    }



}
