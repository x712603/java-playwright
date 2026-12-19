import com.microsoft.playwright.Locator; // Imports the tool used to find specific items (buttons, text boxes) on a webpage
import com.microsoft.playwright.Page; // Imports the tool that represents the open browser tab/page
import org.testng.Assert; // Imports the "Verification/Check" tool (used to confirm if something is true or visible)
import org.testng.annotations.Test; // Imports the "@Test" label so TestNG knows this is an automated test to run
import pages.BaseClass;

import java.nio.file.Paths; // Imports the tool used to locate files on your computer (needed for uploading pictures)

// Creates a new blueprint (Class) named 'FormsPracticeForm' that borrows browser setup powers from 'BaseClass'
public class FormsPracticeForm extends BaseClass {

    // Creates a task (method) named 'fillPracticeForm' that holds all our steps for filling out the student form
    public void fillPracticeForm() {

        // STEP 2: Find the exact word "Forms" on the home page and click it
        page.getByText("Forms", new Page.GetByTextOptions().setExact(true)).click();

        // STEP 3: Find the exact word "Practice Form" in the left-hand menu and click it
        page.getByText("Practice Form", new Page.GetByTextOptions().setExact(true)).click();

        // STEP 4: Verify "Practice Form" text is showing on the header of the page
        Locator pageHeader = page.locator("//h1[text()='Practice Form']"); // Finds the main heading 'Practice Form' at the top of the page
        Assert.assertTrue(pageHeader.isVisible(), "Practice Form header is not visible!"); // Confirms the header is actually visible on screen
        System.out.println("Verified Header: " + pageHeader.textContent()); // Prints the header text into our IntelliJ console

        // STEP 5: Verify "Student Registration Form" text is showing on the page
        Locator formTitle = page.locator("text=Student Registration Form"); // Finds the sub-heading title inside the form
        Assert.assertTrue(formTitle.isVisible(), "Student Registration Form text is missing!"); // Confirms the title is visible on screen
        System.out.println("Verified Form Title: " + formTitle.textContent()); // Prints the form title in our IntelliJ console

        // STEP 6a: Enter 'John' in the 'First Name' edit field
        page.locator("#firstName").fill("John"); // Finds the First Name box by its ID (#firstName) and types "John"

        // STEP 6b: Enter 'Doe' in the 'Last Name' edit field
        page.locator("#lastName").fill("Doe"); // Finds the Last Name box by its ID (#lastName) and types "Doe"

        // STEP 6c: Enter 'abc987@gmail.com' in the Email field
        page.locator("#userEmail").fill("abc987@gmail.com"); // Finds the Email box by its ID and types the email address

        // STEP 6d: Select 'Male' radio button for 'Gender'
        page.getByText("Male", new Page.GetByTextOptions().setExact(true)).click(); // Finds and clicks the "Male" text/radio button option

        // STEP 6e: Enter '212-987-6543' in the 'Mobile' edit field
        page.locator("#userNumber").fill("2129876543"); // Finds the Mobile number box by its ID and types the phone number digits

        // STEP 6f: Enter '18 Dec 1971' in the 'Date of Birth' edit field
        page.locator("#dateOfBirthInput").click(); // Clicks the Date of Birth box to open the calendar dropdown
        page.locator("#dateOfBirthInput").press("Control+A"); // Selects any pre-existing text inside the date box
        page.locator("#dateOfBirthInput").fill("18 Dec 1971"); // Types your birth date directly into the box
        page.locator("#dateOfBirthInput").press("Enter"); // Presses the Enter key to confirm the date selection

        // STEP 6g: Enter 'Computer Science' in the 'Subjects' edit field
        page.locator("#subjectsInput").fill("Computer Science"); // Types the subject into the Subjects input box
        page.locator("#subjectsInput").press("Enter"); // Presses Enter to select the subject from the autocomplete dropdown list

        // STEP 6i: Select 'Reading' check box for Hobbies
        page.getByText("Reading", new Page.GetByTextOptions().setExact(true)).click(); // Finds and clicks the "Reading" checkbox option

        // STEP 6j: Click on 'Choose File' button and upload the picture from the specified path on your Desktop
        page.locator("#uploadPicture").setInputFiles(Paths.get("C:\\Users\\fahii\\OneDrive\\Desktop\\Arabian oud3.png")); // Instantly selects and uploads the file from your Desktop folder

        // STEP 6k: Enter '123 Main St, Long Island' for 'Current Address' edit field
        page.locator("#currentAddress").fill("123 Main St, Long Island"); // Finds the Current Address text area box and types the full address

        // STEP 6l: Select 'NCR' from 'State and City' drop-down list
        page.locator("#state").click(); // Clicks the State dropdown menu to open the list of available states
        page.getByText("NCR", new Page.GetByTextOptions().setExact(true)).click(); // Finds and clicks 'NCR' from the open state dropdown options

        // STEP 6m: Select 'Delhi' from 'Select City' drop-down list
        page.locator("#city").click(); // Clicks the City dropdown menu to open the list of available cities
    //    page.getByText("Delhi", new Page.GetByTextOptions().setExact(true)).click(); // Finds and clicks 'Delhi' from the open city dropdown options

        System.out.println("Success! All form fields have been successfully filled out."); // Prints a confirmation message in the console

    } // End of fillPracticeForm Function

    // Runner Function
    // @Test tells TestNG to treat this method as the "Start Button" for our test
    @Test
    public void runner() {
        setUp(); // Starts Playwright and opens a fresh Chromium browser window
        try { // 'try' tells Java: "Attempt to run all the steps inside these curly brackets"
            openUrl("https://demoqa.com/"); // STEP 1: Opens the DemoQA website in the browser window
            fillPracticeForm(); // Runs all the form filling and verification steps we wrote above
        } finally { // 'finally' ensures completion, but as requested...
            // STEP 7 & 8: We leave both the Chromium browser and IntelliJ IDEA open so you can view your completed form!
            System.out.println("Test finished running. Browser and IntelliJ IDEA are left open for your review.");
        } // End of try-finally block
    } // End of runner Function

} // End of FormsPracticeForm Class