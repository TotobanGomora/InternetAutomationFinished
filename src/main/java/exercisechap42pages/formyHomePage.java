package exercisechap42pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class formyHomePage {
    private WebDriver driver;

    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By jobTitleField =  By.id("job-title");
    private By hlevelEd = By.id("radio-button-1"); //highest level of education
    private By sex = By.id("checkbox-1");
    private By yearsMenu = By.id("select-menu");
    private By dateField = By.id("datepicker");
    private By submitButton = By.cssSelector("body > div.container > form > div > div:nth-child(15) > a");



    public void setfirstName(String firstName){
        driver.findElement(firstNameField).sendKeys(firstName);
    }

    public void setlastName(String lastName){
        driver.findElement(lastNameField).sendKeys(lastName);
    }

    public void setjobTitle(String jobTitle){
        driver.findElement(jobTitleField).sendKeys(jobTitle);
    }

    public void sethlevelEd(){
        driver.findElement(hlevelEd).click();
    }

    public void setSex(){
        driver.findElement(sex).click();
    }

    public void setYearsMenu() {
        driver.findElement(yearsMenu).click();
    }

    public void setDate(String date){
        driver.findElement(dateField).sendKeys(date);
    }

    public FormSubbmited clickSubmitButton(){
        driver.findElement(submitButton).click();
        return new FormSubbmited(driver);
    }

    public formyHomePage(WebDriver driver) {
        this.driver = driver;
    }
}
