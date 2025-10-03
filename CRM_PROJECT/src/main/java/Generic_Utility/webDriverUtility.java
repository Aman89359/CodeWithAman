package Generic_Utility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class webDriverUtility {

	WebDriver driver;
	Actions act;
	WebDriverWait wait;

	public webDriverUtility(WebDriver driver) {
		this.driver = driver; 								 //this.driver= global driver, driver = local driver;
		this.act = new Actions(driver);
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}

	/**
	 * Maximizes the browser window.
	 */
	public void maximizeWindow() {
		driver.manage().window().maximize();
	}

	public void frame(int index) {
		driver.switchTo().frame(index);
	}

	public void frame(String idOrName) {
		driver.switchTo().frame(idOrName);
	}

	public void frame(WebElement element) {
		driver.switchTo().frame(element);
	}

	public void parentFrame() {
		driver.switchTo().parentFrame();
	}

	public void mainFrame() {
		driver.switchTo().defaultContent();
	}

	/**
	 * Makes the browser fullscreen.
	 */
	public void fullscreenWindow() {
		driver.manage().window().fullscreen();
	}

	/**
	 * Applies implicit wait.
	 */
	public void implicit() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}

	/**
	 * Waits explicitly until the element is visible.
	 */
	public void explicit(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	/**
	 * Waits explicitly until the element is clickable.
	 */
	public void waitForElementClickable(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	/**
	 * Waits explicitly until an element is invisible.
	 */
	public void waitForElementInvisibility(WebElement element, int timeOutSeconds) {
		new WebDriverWait(driver, Duration.ofSeconds(timeOutSeconds)).until(ExpectedConditions.invisibilityOf(element));
	}

	/**
	 * Waits explicitly for specific text to be present in an element.
	 */
	public void waitForTextInElement(WebElement element, String text, int timeOutSeconds) {
		new WebDriverWait(driver, Duration.ofSeconds(timeOutSeconds))
				.until(ExpectedConditions.textToBePresentInElement(element, text));
	}

	/**
	 * Fluent wait example: Waits for an element to be present, polling every 500ms.
	 */
	public WebElement fluentWaitForElement(final By locator, int timeoutSeconds) {
		Wait<WebDriver> fluentWait = new FluentWait<>(driver).withTimeout(Duration.ofSeconds(timeoutSeconds))
				.pollingEvery(Duration.ofMillis(500)).ignoring(NoSuchElementException.class);

		return fluentWait.until(new Function<WebDriver, WebElement>() {
			public WebElement apply(WebDriver driver) {
				return driver.findElement(locator);
			}
		});
	}

	/**
	 * Waits for the page title to contain given text.
	 */
	public void waitForTitleContains(String titlePart, int timeOutSeconds) {
		new WebDriverWait(driver, Duration.ofSeconds(timeOutSeconds))
				.until(ExpectedConditions.titleContains(titlePart));
	}

	/**
	 * Waits for the URL to contain given text.
	 */
	public void waitForUrlContains(String urlFraction, int timeOutSeconds) {
		new WebDriverWait(driver, Duration.ofSeconds(timeOutSeconds))
				.until(ExpectedConditions.urlContains(urlFraction));
	}

	/**
	 * Selects dropdown option by index.
	 */
	public void select(WebElement element, int index) {
		Select sel = new Select(element);
		sel.selectByIndex(index);
	}

	/**
	 * Selects dropdown option by value.
	 */
	public void select(WebElement element, String value) {
		Select sel = new Select(element);
		sel.selectByValue(value);
	}

	/**
	 * Selects dropdown option by visible text.
	 */
	public void select(String visibleText, WebElement element) {
		Select sel = new Select(element);
		sel.selectByVisibleText(visibleText);
	}

	// ===== Basic Mouse Actions =====

	/**
	 * Performs mouse hover on the given element.
	 */
	public void hover(WebElement element) {
		act.moveToElement(element).build().perform();
	}

	/**
	 * Performs right-click on the given element.
	 */
	public void rightClick(WebElement element) {
		act.contextClick(element).build().perform();
	}

	/**
	 * Performs double-click on the given element.
	 */
	public void doubleClickOnElement(WebElement element) {
		act.doubleClick(element).perform();
	}

	/**
	 * Clicks and holds the given element.
	 */
	public void clickAndHold(WebElement element) {
		act.clickAndHold(element).perform();
	}

	/**
	 * Drags source element and drops onto target element.
	 */
	public void dragAndDrop(WebElement source, WebElement target) {
		act.dragAndDrop(source, target).perform();
	}

	/**
	 * Moves slider input element by offset.
	 */
	public void moveSliderByOffset(WebElement slider, int xOffset) {
		act.clickAndHold(slider).moveByOffset(xOffset, 0).release().perform();
	}

	// ===== Scroll Methods =====

	/**
	 * Scrolls the page to bring the element into view.
	 */
	public void scrollIntoView(WebElement element, boolean bool) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(" + bool + ");", element);
	}

	/**
	 * Scrolls by the given X and Y offset.
	 */
	public void scrollByOffset(int x, int y) {
		((JavascriptExecutor) driver).executeScript("window.scrollBy(" + x + "," + y + ")");
	}

	/**
	 * Waits for an element to be clickable and clicks it.
	 */
	public void waitAndClick(WebElement element) {
		waitForElementClickable(element);
		element.click();
	}

	/**
	 * Sends keys to an element after clearing existing text.
	 */
	public void clearAndSendKeys(WebElement element, String text) {
		element.clear();
		element.sendKeys(text);
	}

	/**
	 * Sends keyboard key to element.
	 */
	public void sendKeyboardKey(WebElement element, Keys key) {
		element.sendKeys(key);
	}

	// ===== Browser Navigation Utilities =====

	/**
	 * Navigates back in browser history.
	 */
	public void navigateBack() {
		driver.navigate().back();
	}

	/**
	 * Navigates forward in browser history.
	 */
	public void navigateForward() {
		driver.navigate().forward();
	}

	/**
	 * Refreshes the current page.
	 */
	public void refresh() {
		driver.navigate().refresh();
	}

	// ===== Keyboard Shortcuts =====

	/**
	 * Presses the Enter key on the specified element.
	 */
	public void pressEnter(WebElement element) {
		element.sendKeys(Keys.ENTER);
	}

	/**
	 * Presses the Escape key on the specified element.
	 */
	public void pressEscape(WebElement element) {
		element.sendKeys(Keys.ESCAPE);
	}

	/**
	 * Presses the Tab key on the specified element.
	 */
	public void pressTab(WebElement element) {
		element.sendKeys(Keys.TAB);
	}

	/**
	 * Presses Ctrl + A (Select All) on the specified element.
	 */
	public void pressCtrlA(WebElement element) {
		element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
	}

	/**
	 * Presses Ctrl + C (Copy) on the specified element.
	 */
	public void pressCtrlC(WebElement element) {
		element.sendKeys(Keys.chord(Keys.CONTROL, "c"));
	}

	/**
	 * Presses Ctrl + V (Paste) on the specified element.
	 */
	public void pressCtrlV(WebElement element) {
		element.sendKeys(Keys.chord(Keys.CONTROL, "v"));
	}

	// ===== Screenshot Methods =====

	/**
	 * Takes screenshot and stores with given name.
	 */
	public void takeScreenshot(String screenshotName) throws IOException {
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File dest = new File("./screenshots/" + screenshotName + ".png");
		FileHandler.copy(src, dest);
	}

	/**
	 * Takes screenshot with timestamp appended to the name.
	 */
	public void takeScreenshotWithTimestamp(String baseName) throws IOException {
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HHmmss_ddMMyyyy");
		LocalDateTime now = LocalDateTime.now();
		String timestamp = dtf.format(now);
		takeScreenshot(baseName + "_" + timestamp);
	}

	// ===== Alert Handling =====

	/**
	 * Accepts alert popup.
	 */
	public void acceptAlert() {
		driver.switchTo().alert().accept();
	}

	/**
	 * Dismisses alert popup.
	 */
	public void dismissAlert() {
		driver.switchTo().alert().dismiss();
	}

	/**
	 * Returns alert text.
	 * 
	 * @return Alert text
	 */
	public String getAlertText() {
		return driver.switchTo().alert().getText();
	}

	/**
	 * Sends text to alert prompt.
	 */
	public void sendTextToAlert(String text) {
		driver.switchTo().alert().sendKeys(text);
	}

	// ===== JavaScript Executor Methods =====

	/**
	 * Executes JavaScript to click an element.
	 */
	public void jsClick(WebElement element) {
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
	}

	/**
	 * Executes JavaScript to set value of an element.
	 * 
	 */
	public void jsSetValue(WebElement element, String value) {
		((JavascriptExecutor) driver).executeScript("arguments[0].value='" + value + "';", element);
	}

	/**
	 * Executes JavaScript to get value of an element.
	 */
	public String jsGetValue(WebElement element) {
		return (String) ((JavascriptExecutor) driver).executeScript("return arguments[0].value;", element);
	}

	/**
	 * Scrolls the page down to the bottom using JavaScript.
	 */
	public void jsScrollToBottom() {
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
	}

	/**
	 * Scrolls the page up to the top using JavaScript.
	 */
	public void jsScrollToTop() {
		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
	}

	// ===== Window and Tab Handling =====

	/**
	 * Switches to a window/tab by title.
	 * 
	 * @param partialWindowTitle Partial or full window title
	 */
	public void switchToWindowByTitle(String partialWindowTitle) {
		Set<String> windowHandles = driver.getWindowHandles();
		for (String handle : windowHandles) {
			driver.switchTo().window(handle);
			if (driver.getTitle().contains(partialWindowTitle)) {
				break;
			}
		}
	}

	/**
	 * Switches to the window/tab by URL.
	 */
	public void switchToWindowByUrl(String partialUrl) {
		Set<String> windowHandles = driver.getWindowHandles();
		for (String handle : windowHandles) {
			driver.switchTo().window(handle);
			if (driver.getCurrentUrl().contains(partialUrl)) {
				break;
			}
		}
	}

	/**
	 * Switches to the parent window.
	 */
	public void switchToParentWindow(String parentWindowHandle) {
		driver.switchTo().window(parentWindowHandle);
	}

	/**
	 * Closes all windows except parent.
	 */
	public void closeAllChildWindows(String parentWindowHandle) throws InterruptedException {
		Set<String> windowHandles = driver.getWindowHandles();
		for (String handle : windowHandles) {
			if (!handle.equals(parentWindowHandle)) {
				driver.switchTo().window(handle);
				Thread.sleep(1000);
				driver.close();
			}
		}
		driver.switchTo().window(parentWindowHandle);
	}
}
