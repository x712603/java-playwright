package pages;

import com.microsoft.playwright.Page;
import org.testng.ITestResult;
import org.testng.annotations.Test;


public class RadioButtonPg extends BaseClass {


    public RadioButtonPg(Page page) {
        super(page);
    }

    // This method performs all the actions on the Radio Button page
    public void radioButtonValidation() {


        // Step 1: Click on Elements from the DemoQA home page
        page.getByText("Elements",
                new Page.GetByTextOptions().setExact(true)).click();


        // Step 2: Click on Radio Button from the left-hand menu
        page.getByText("Radio Button",
                new Page.GetByTextOptions().setExact(true)).click();


        // Step 3: Find the Yes radio button and click it
        page.getByText("Yes",
                new Page.GetByTextOptions().setExact(true)).click();

        String radioButtonCheckClickConfirmationMessage =page.locator("//p[contains(text(), 'You have selected')]").textContent();
        System.out.println(radioButtonCheckClickConfirmationMessage);




    }    // End of radioButtonValidation Function


    // Runner Function
    // @Test identifies a method that TestNG can execute as test. Method that runs our automation.
//    @Test
//    public void runner() {
//        setUp();  // Step 4: Start the Chromium browser and Playwright
//        try {
//            openUrl("https://demoqa.com/"); //Open DemoQA website
//            radioButtonValidation();  //Click on 'Yes' radio button
//        } finally {
//            tearDown();  //Close Chromium browser
//        }
//    }
}// End of Class



