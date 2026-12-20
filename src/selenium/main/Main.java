package com.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.Set;

public class Main {

    WebDriver driver;

    // Browser Setup
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/");
        System.out.println("Website Opened");
    }

    // 1. Text Testing
    public boolean textTest() {
        driver.get("https://the-internet.herokuapp.com/login");

        driver.findElement(By.id("username")).sendKeys("tomsmith");
        driver.findElement(By.id("password")).sendKeys("SuperSecretPassword!");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        return driver.findElement(By.id("flash"))
                     .getText().contains("You logged into a secure area!");
    }

    // 2. Button Testing
    public boolean buttonTest() {
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");

        driver.findElement(By.xpath("//button[text()='Add Element']")).click();

        return driver.findElement(By.xpath("//button[text()='Delete']"))
                     .isDisplayed();
    }

    // 3. Checkbox Testing
    public boolean checkboxTest() {
        driver.get("https://the-internet.herokuapp.com/checkboxes");

        WebElement checkbox = driver.findElements(
            By.cssSelector("input[type='checkbox']")
        ).get(0);

        checkbox.click();

        return checkbox.isSelected();
    }

    // 4. Click Testing
    public boolean clickTest() {
        driver.get("https://the-internet.herokuapp.com/");

        driver.findElement(By.linkText("Checkboxes")).click();

        return driver.findElement(By.tagName("h3"))
                     .getText().equals("Checkboxes");
    }

    // 5. Keys Testing
    public boolean keysTest() {
        driver.get("https://the-internet.herokuapp.com/login");

        driver.findElement(By.id("username")).sendKeys("tomsmith");

        String value = driver.findElement(By.id("username"))
                             .getAttribute("value");

        return value.equals("tomsmith");
    }

    // 6. Navigation Testing
    public boolean navigationTest() {
        driver.get("https://the-internet.herokuapp.com/login");

        driver.navigate().to("https://the-internet.herokuapp.com/checkboxes");
        driver.navigate().back();
        driver.navigate().forward();
        driver.navigate().refresh();

        return driver.getCurrentUrl().contains("checkboxes");
    }

    // 7. Manage Browser
    public boolean manageTest() {
        driver.manage().window().maximize();
        driver.manage().window().minimize();
        driver.manage().window().maximize();

        return driver.manage().window().getSize().getWidth() > 0;
    }

    // 8. Windows Testing
    public boolean windowsTest() {
        driver.get("https://the-internet.herokuapp.com/windows");

        String firstWindow = driver.getWindowHandle();

        driver.findElement(By.linkText("Click Here")).click();

        Set<String> windows = driver.getWindowHandles();

        for (String window : windows) {
            if (!window.equals(firstWindow)) {
                driver.switchTo().window(window);

                String heading = driver.findElement(By.tagName("h3"))
                                       .getText();

                driver.close();
                driver.switchTo().window(firstWindow);

                return heading.equals("New Window");
            }
        }

        return false;
    }

    // 9. Dropdown Testing
    public boolean dropdownTest() {
        driver.get("https://the-internet.herokuapp.com/dropdown");

        Select dropdown = new Select(
            driver.findElement(By.id("dropdown"))
        );

        dropdown.selectByVisibleText("Option 1");

        return dropdown.getFirstSelectedOption()
                       .getText().equals("Option 1");
    }

    // Close Browser
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
            System.out.println("Browser Closed");
        }
    }
}
