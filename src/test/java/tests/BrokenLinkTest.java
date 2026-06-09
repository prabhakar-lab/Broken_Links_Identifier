package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.*;

public class BrokenLinkTest extends BaseTest {

    @Test(dataProvider="allLinks", dataProviderClass=dataprovider.LinkDataProvider.class)
    public void validateLinks(String url){

        int statusCode=utils.LinkValidator.getStatusCode(url);
        utils.ExcelUtils.writeResult(url, statusCode);
        System.out.println(url + " --> " + statusCode);
        Assert.assertTrue(statusCode<400,"Broken Link Found  : "+url + "status : "+statusCode);

    }

    @AfterClass
    public void generateReport(){
        utils.ExcelUtils.saveReport();
    }
}
