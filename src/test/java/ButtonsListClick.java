import com.microsoft.playwright.Locator; // Imports the tool used to find specific items (buttons, text) on a webpage
import com.microsoft.playwright.Page; // Imports the tool that represents the open browser tab/page
import com.microsoft.playwright.options.MouseButton; // Imports mouse options so we can tell the robot to "Right Click"
import org.testng.Assert; // Imports the "Verification/Check" tool (used to confirm if something is true or visible)
import org.testng.ITestResult;
import org.testng.annotations.Test; // Imports the "@Test" label so TestNG knows this is an automated test to run
import pages.BaseClass;


// Creates a new blueprint (Class) named 'ButtonsPg' that borrows browser setup powers from 'BaseClass'
public class ButtonsListClick extends BaseClass {

    // Creates a task (method) named 'buttonsValidation' that holds all our steps for the Buttons page
    public void buttonsValidation() {

        // STEP 2: Find the exact word "Elements" on the home page and click it
        page.getByText("Elements", new Page.GetByTextOptions().setExact(true)).click();

        // STEP 3: Find the exact word "Buttons" in the left-hand menu and click it
        page.getByText("Buttons", new Page.GetByTextOptions().setExact(true)).click();

        // STEP 4: Verify we are on the Buttons page by checking the main title ("Buttons") at the top
        Locator pageTitle = page.locator("//h1[text()='Buttons']"); // Finds the main heading 'Buttons' at the top of the page
        Assert.assertTrue(pageTitle.isVisible(), "Buttons page title is not visible!"); // Confirms the title is actually visible on screen
        System.out.println("Verified Page Title: " + pageTitle.textContent()); // Prints the title text into our IntelliJ console

        // STEP 5 & 6: Locate all three buttons and verify they are available (visible) on the page
        Locator doubleClickBtn = page.getByText("Double Click Me", new Page.GetByTextOptions().setExact(true)); // Finds the 'Double Click Me' button
        Locator rightClickBtn = page.getByText("Right Click Me", new Page.GetByTextOptions().setExact(true)); // Finds the 'Right Click Me' button
        Locator clickMeBtn = page.getByText("Click Me", new Page.GetByTextOptions().setExact(true)); // Finds the exact 'Click Me' button (ignores the other two)

        Assert.assertTrue(doubleClickBtn.isVisible(), "Double Click Me button is missing!"); // Checks that 'Double Click Me' is visible on screen
        Assert.assertTrue(rightClickBtn.isVisible(), "Right Click Me button is missing!"); // Checks that 'Right Click Me' is visible on screen
        Assert.assertTrue(clickMeBtn.isVisible(), "Click Me button is missing!"); // Checks that 'Click Me' is visible on screen
        System.out.println("All three buttons are verified and available!"); // Prints a confirmation note in the console

        // STEP 7: Double-click the 'Double Click Me' button and capture the confirmation message
        doubleClickBtn.dblclick(); // Tells the robot to double-click the button
        String doubleClickMessage = page.locator("#doubleClickMessage").textContent(); // Grabs the text that appears after double-clicking
        System.out.println(doubleClickMessage); // Prints "You have done a double click" in the console

        // STEP 8: Right-click the 'Right Click Me' button and capture the confirmation message
        rightClickBtn.click(new Locator.ClickOptions().setButton(MouseButton.RIGHT)); // Tells the robot to press the RIGHT mouse button on it
        String rightClickMessage = page.locator("#rightClickMessage").textContent(); // Grabs the text that appears after right-clicking
        System.out.println(rightClickMessage); // Prints "You have done a right click" in the console

        // STEP 9: Normal left-click the 'Click Me' button and capture the confirmation message
        clickMeBtn.click(); // Tells the robot to do a normal single left-click
        String dynamicClickMessage = page.locator("#dynamicClickMessage").textContent(); // Grabs the text that appears after clicking
        System.out.println(dynamicClickMessage); // Prints "You have done a dynamic click" in the console

    } // End of buttonsValidation Function

    // Runner Function
    // @Test tells TestNG to treat this method as the "Start Button" for our test
    @Test
    public void runner(ITestResult result) {
        setUp(); // Starts Playwright and opens a fresh Chromium browser window
        try { // 'try' tells Java: "Attempt to run all the steps inside these curly brackets"
            openUrl("https://demoqa.com/"); // STEP 1: Opens the DemoQA website in the browser
            buttonsValidation(); // Runs all the button verification and clicking steps we wrote above
        } finally { // 'finally' guarantees that no matter what happens (even if a step fails), the code below WILL run
            tearDown(result); // STEP 10: Closes ONLY the Chromium browser while leaving IntelliJ IDEA open
        } // End of try-finally block
    } // End of runner Function

} // End of ButtonsListClick Class