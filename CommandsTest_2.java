import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CommandsTest_2 {
    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 1) Open the Chrome browser.
        driver.get("https://www.google.com");

        // 2) Navigate to
        driver.navigate().to("http://the-internet.herokuapp.com/dynamic_controls");

        WebElement button = driver.findElement(By.xpath("//button[@onclick='swapInput()']"));
        String buttonEnable = button.getText();

        // 3) Click the “Enable” button.
        button.click();

        // 4) Wait until input field becomes enabled
        WebElement inputField = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("input[type='text']")));

        // Wait until message appears
        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("message")));

        String text = message.getText();

        if (inputField.isEnabled() && message.isDisplayed() && text.equals("It's enabled!")) {
            System.out.println("Input field enabled and text: " + text + " - is visible");
        } else {
            System.out.println("Something is wrong");
        }

        // 5) Check that the button text has changed from “Enable” to “Disable”.
        String buttonDisable = button.getText();

        if (buttonEnable.equals(buttonDisable)) {
            System.out.println("Button name has not changed");
        } else {
            System.out.println("Button text changed successfully");
        }

        // 6) Enter "Bootcamp" in the input field and then clear it.
        inputField.sendKeys("Bootcamp");
        wait.until(ExpectedConditions.attributeToBe(inputField, "value", "Bootcamp"));
        inputField.clear();
        
        wait.until(ExpectedConditions.attributeToBe(inputField, "value", ""));

        // 7) Navigate to drag_and_drop page
        driver.navigate().to("http://the-internet.herokuapp.com/drag_and_drop");

        // 8) Check that columns A and B have the same Y coordinate.
        WebElement boxA = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("column-a")));
        WebElement boxB = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("column-b")));

        int coordinateA = boxA.getRect().y;
        int coordinateB = boxB.getRect().y;

        if (coordinateA == coordinateB) {
            System.out.println("A and B have the same Y coordinate: " + coordinateA);
        } else {
            System.out.println("A and B have different Y coordinate. \nA = " + coordinateA + "  B = " + coordinateB);
        }

        driver.quit();
    }
}
