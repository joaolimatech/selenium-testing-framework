package part3_4.com.demoqa.base.tests.part3.elements;

import org.testng.Assert;
import org.testng.annotations.Test;
import part3_4.com.demoqa.base.BaseTest;

public class LinkTest extends BaseTest {

    @Test
    public void testLink(){
        var linksPage = homePage.goToElements().clickLinkPage();
        linksPage.clickLink("bad-request");
        String actualResponse = linksPage.getResponseLink();
        Assert.assertTrue(actualResponse.contains("400")
        && actualResponse.contains("Bad Request"),
                String.format("\nActual response : %s . It doesnt  contains '400' or 'Bad Request'",actualResponse)
        );
    }

}
