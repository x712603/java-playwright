import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.BaseClass;


public class WebTables extends BaseClass {

    Locator loc2;
    Locator loc3;
    Locator loc4;
    Locator loc5;
    Locator loc6;

    public WebTables(){
        Locator elementLink = page.getByText("Elements");
        elementLink.click();

        //printing the page title
        page.title();
        System.out.println(page.title());

        //validate by Assertion that we are on the right page.
        Assert.assertEquals(page.title(),"demosite");


        //fill the text box form
        Locator listOfItemsInElement = page.locator("//ul[@class='menu-list']/child::li").nth(0);
        listOfItemsInElement.click();
        Locator submitButton = page.locator("#submit");
        submitButton.isVisible();


        //fill the form
//        Locator fullName = page.getByPlaceholder("Full Name");
//        fullName.fill("John doe");

        helperFunction_FillTheForm("Full Name", "John doe");
        helperFunction_FillTheForm("name@example.com", "Johndoe@gmail.com");
        helperFunction_FillTheForm("Current Address", "123 Main St");

//        Locator fullName = page.getByPlaceholder("Full Name");
//        fullName.fill("John doe");
        page.locator("#permanentAddress").fill("123 Main St, Colorado");
        //    submitButton.click();

    }

    public void checkBoxTest(){
        //click on Check box from left menu list
        Locator checkBox = page.locator("//ul[@class='menu-list']/child::li").nth(1);
        checkBox.click();
        Locator checkBox2 = page.locator("[role=checkbox]");
        Boolean bol = checkBox2.isChecked();
        Assert.assertFalse(bol);

        //make sure the checkbox is checked after clicking
        checkBox2.click();
        checkBox2.isVisible();


        //Assertion for visible text
        page.getByText("You have selected :").isVisible();
        page.getByText("home", new Page.GetByTextOptions().setExact(true)).isVisible();
        page.getByText("desktop", new Page.GetByTextOptions().setExact(true)).isVisible();


    }
    public void helperFunction_FillTheForm(String locatorValue, String dataValue ){
        page.getByPlaceholder(locatorValue).fill(dataValue);
    }

    public void funct2(){
    }
    public void funct3(){
    }


    //new code for Web Table_11.21.26
    public void radioButtonValidation(){
        Locator webTableSection = page.locator("//ul[@class='menu-list']/ child::li").nth(2);
        webTableSection.click();

        page.getByText("First Name").isVisible();
        page.getByText("Last Name").isVisible();
        page.getByText("Age").isVisible();

        page.getByText("Email").isVisible();
        page.getByText("Salary").isVisible();
        page.getByText("Department").isVisible();
        page.getByText("Action").isVisible();

    }

    public void addARecord(){    //Student will complete that
        Locator addButton = page.locator(("#addNewRecordButton"));
        addButton.click();

        Locator idField = page.locator("//inpute[@id='firstName']");
        idField.fill("Johnson");

    }


    //the record is added to the table
    public void validDateNewRecord(){
        Locator firstName = page.locator("//td[normalize-space()='John']");
        String fName= firstName.textContent();
        Assert.assertTrue(fName.contains("John"));

        Locator lastName = page.locator("//td[text(0='Dow']");
        String lName= lastName.textContent();
        Assert.assertTrue(lName.contains("Dow"));

        //We can use the text() method to create Xpath
        // contain().

    }

    public void helper_headerRowLocator(String headerName){
        page.getByText(headerName).isVisible();
    }


    //Runner Function
    @Test
    public void runner() throws InterruptedException {
        setUp();
        openUrl("https://demoqa.com/");
       // clickElementLink();
        checkBoxTest();

    }


}
