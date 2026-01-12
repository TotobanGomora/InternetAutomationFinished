package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import javax.management.Notification;

public class HomePage {
    private WebDriver driver;
    private By authenticationLink = By.linkText("Form Authentication");

    public HomePage(WebDriver driver) {
        this.driver = driver;

    }
    public LoginPage clickFormAuthentication(){
        driver.findElement(authenticationLink).click();
        return new LoginPage(driver);
    }

    public void clickLink(String linkText){
        driver.findElement(By.linkText(linkText)).click();
    }

    public HoversPage clickHovers(){
        clickLink("Hovers");
        return new HoversPage(driver);
    }

    public KeyPressesPage clickKeyPresses(){
        clickLink("Key Presses");
        return new KeyPressesPage(driver);
    }

    public HorizontalSlider clickHorizontalSlider(){
        clickLink("Horizontal Slider");
        return new HorizontalSlider(driver);
    }

    public AlertsPage clickJavaScriptAlerts(){
        clickLink("JavaScript Alerts");
        return new AlertsPage(driver);
    }

    public FileUploadPage clickFileUpload(){
        clickLink("File Upload");
        return new FileUploadPage(driver);
    }

    public ContextMenuPage clickContextMenu(){
        clickLink("Context Menu");
        return new ContextMenuPage(driver);
    }

    public WysiwygEditorPage clickWysiwygEditor(){
        clickLink("WYSIWYG Editor");
        return new WysiwygEditorPage(driver);
    }

    public DynamicLoadingPage clickDynamicLoading(){
        clickLink("Dynamic Loading");
        return new DynamicLoadingPage(driver);
    }

    public LargeAndDeepDomPage clickLargeAndDeep(){
        clickLink("Large & Deep DOM");
        return new LargeAndDeepDomPage(driver);
    }

    public InfiniteScrollPage clickInfiniteScroll(){
        clickLink("Infinite Scroll");
        return new InfiniteScrollPage(driver);
    }

    public AddRemoveElementsPage clickAddRemoveElements(){
        clickLink("Add/Remove Elements");
        return new AddRemoveElementsPage(driver);
    }

    public StatusCodePage clickStatusCode(){
        clickLink("Status Codes");
        return new StatusCodePage(driver);
    }

    public InputPage clickInputs(){
        clickLink("Inputs");
        return new InputPage(driver);
    }

    public BrokenImagesPage clickBrokenImages(){
        clickLink("Broken Images");
        return new BrokenImagesPage(driver);
    }

    public DynamicContentPage clickDynamicContent(){
        clickLink("Dynamic Content");
        return new DynamicContentPage(driver);
    }

    public MultipleWindowsPage clickMultipleWindows(){
        clickLink("Multiple Windows");
        return new MultipleWindowsPage(driver);
    }

    public DragAndDropPage clickDragAndDrop(){
        clickLink("Drag and Drop");
        return new DragAndDropPage(driver);
    }

    public TyposPage clickTypos(){
        clickLink("Typos");
        return new TyposPage(driver);
    }

    public DigestAuth clickDigestAuth(){
        clickLink("Basic Auth");
        return new DigestAuth(driver);
    }

    public EntryAd clickEntryAd(){
        clickLink("Entry Ad");
        return new EntryAd(driver);
    }

    public FloatingMenu clickFloatingMenu(){
        clickLink("Floating Menu");
        return new FloatingMenu(driver);
    }

    public DisappearingElements clickDisappearingElements(){
        clickLink("Disappearing Elements");
        return new DisappearingElements(driver);
    }

    public NotificationMessage clickNotificationMessage(){
        clickLink("Notification Message");
        return new NotificationMessage(driver);
    }

    public ShadowDOM clickShadowDom(){
        clickLink("Shadow DOM");
        return new ShadowDOM(driver);
    }

    public  DynamicControlsPage clickDynamicControls(){
        clickLink("Dynamic Controls");
        return new DynamicControlsPage(driver);
    }

    public ExitIntentPage clickExitIntent(){
        clickLink("Exit Intent");
        return new ExitIntentPage(driver);
    }
    /*public void inputUser(String user){
        driver.switchTo().alert().sendKeys(user);
    }*/



}
