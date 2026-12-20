package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import com.tests.Main;

public class SeleniumTest {

    Main obj = new Main();

    @BeforeMethod
    public void openBrowser() {
        obj.setup();
    }

    @Test
    public void testText() {
        Assert.assertTrue(obj.textTest());
        System.out.println("Text Test Passed");
    }

    @Test
    public void testButton() {
        Assert.assertTrue(obj.buttonTest());
        System.out.println("Button Test Passed");
    }

    @Test
    public void testCheckbox() {
        Assert.assertTrue(obj.checkboxTest());
        System.out.println("Checkbox Test Passed");
    }

    @Test
    public void testClick() {
        Assert.assertTrue(obj.clickTest());
        System.out.println("Click Test Passed");
    }

    @Test
    public void testKeys() {
        Assert.assertTrue(obj.keysTest());
        System.out.println("Keys Test Passed");
    }

    @Test
    public void testNavigation() {
        Assert.assertTrue(obj.navigationTest());
        System.out.println("Navigation Test Passed");
    }

    @Test
    public void testManage() {
        Assert.assertTrue(obj.manageTest());
        System.out.println("Manage Test Passed");
    }

    @Test
    public void testWindows() {
        Assert.assertTrue(obj.windowsTest());
        System.out.println("Windows Test Passed");
    }

    @Test
    public void testDropdown() {
        Assert.assertTrue(obj.dropdownTest());
        System.out.println("Dropdown Test Passed");
    }

    @AfterMethod
    public void closeBrowser() {
        obj.closeBrowser();
    }
}
