package Pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import hooks.Hooks;

public class LoginPage {

	WebDriverWait wait;
	By searchBox = By.xpath("//input[@id='twotabsearchtextbox']");
	By searchBtn = By.id("nav-search-submit-button");
	By AmazonLogo = By.xpath("//a[@id='nav-logo-sprites']");
	By Hpfilter = By.xpath("//li[@id='p_123/308445']//a");
	By hpProductTitle = By.xpath("(//div[@data-component-type='s-search-result']//h2//span[contains(text(),'HP')])[1]");
	By Firstproduct = By.xpath("(//div[@data-component-type='s-search-result']//h2//span)[1]");
	By sortbyProduct = By.xpath("//select[@id='s-result-sort-select']");
	By firstproduct = By.xpath("(//span[@class='a-price-whole'])[1]");
	By secondproduct = By.xpath("(//span[@class='a-price-whole'])[2]");
	By addToCartBtn = By.xpath("(//*[@id='add-to-cart-button'])[last()]");
	By allPrices = By.xpath("//div[@data-component-type='s-search-result']//span[@class='a-price-whole']");
	By productTitle = By.xpath("//div[@data-component-type='s-search-result']//h2//span");

	public void isHomepageisDisplayed() {
		WebElement logo = Hooks.wait.until(ExpectedConditions.visibilityOfElementLocated(AmazonLogo));
		Assert.assertTrue(logo.isDisplayed(), "Amazon logo is not displayed!");

	}

	public void searchproduct(String product) {
		WebElement box = Hooks.wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
		box.clear();
		box.sendKeys(product);
		Hooks.driver.findElement(searchBtn).click();
	}

	public void verifySearchResult(String product) {
		Hooks.wait.until(ExpectedConditions.titleContains(product));
		Assert.assertTrue(Hooks.driver.getTitle().toLowerCase().contains(product.toLowerCase()));
	}

	public void verifySearchboxValue(String expectedproduct) {
		String actualValue = Hooks.wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox))
				.getAttribute("value");
		Assert.assertEquals(actualValue, expectedproduct);

	}

	public void hpbrandlap() {
		Hooks.wait.until(ExpectedConditions.elementToBeClickable(Hpfilter)).click();
	}

	public void verifyhplaptop() {
		String title = Hooks.wait.until(ExpectedConditions.visibilityOfElementLocated(hpProductTitle)).getText();
		Assert.assertTrue(title.toLowerCase().contains("hp"));
	}

	public void sortbylowandhigh() {
		Select select = new Select(Hooks.wait.until(ExpectedConditions.presenceOfElementLocated(sortbyProduct)));
		select.selectByVisibleText("Price: Low to High");
	}

	public void verifyprice() {
		int first = Integer.parseInt(Hooks.wait.until(ExpectedConditions.visibilityOfElementLocated(firstproduct))
				.getText().replace(",", ""));
		int second = Integer.parseInt(Hooks.wait.until(ExpectedConditions.visibilityOfElementLocated(secondproduct))
				.getText().replace(",", ""));
		Assert.assertTrue(first <= second, "price are not sorted Low to High");
	}

	public void Swichtab() {
		String parentWindow = Hooks.driver.getWindowHandle();
		WebElement product = Hooks.wait.until(ExpectedConditions.presenceOfElementLocated(Firstproduct));
		JavascriptExecutor js = (JavascriptExecutor) Hooks.driver;
		js.executeScript("arguments[0].click();", product);

		for (String window : Hooks.driver.getWindowHandles()) {
			if (!window.equals(parentWindow)) {
				Hooks.driver.switchTo().window(window);
				break;
			}
		}
	}

	public void clickAddtocart() {
		WebElement btn = Hooks.wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));
		JavascriptExecutor js = (JavascriptExecutor) Hooks.driver;
		js.executeScript("arguments[0].scrollIntoView(true);", btn);
		js.executeScript("arguments[0].click();", btn);

	}

	public void sorthighlow() {
		Select select = new Select(Hooks.wait.until(ExpectedConditions.visibilityOfElementLocated(sortbyProduct)));
		select.selectByContainsVisibleText("Price: High to Low");

	}
	
	public void verifyPriceDecending() {
		List<WebElement> priceElements = Hooks.wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(allPrices));
		List<Integer> prices = new ArrayList<>();
		for (int i=0; i< Math.min(5, priceElements.size()); i++){
			String priceText= priceElements.get(i).getText().replaceAll("[^0-9]", "");
			if(!priceText.isEmpty()) {
				prices.add(Integer.parseInt(priceText));
			}
		}
		for(int i =0; i<prices.size()-1;i++) {
		Assert.assertTrue(prices.get(i)>=prices.get(i + 1),"Prices not sorted High To Low:" + prices);
		}
	}
	
	
	public void sortNewArrivals() {
		Select select = new Select(Hooks.wait.until(ExpectedConditions.presenceOfElementLocated(sortbyProduct)));
		select.selectByContainsVisibleText("Newest Arrivals");
				
	}
	
	public void verifyNewsetArivals() {
		Select select = new Select (Hooks.wait.until(ExpectedConditions.presenceOfElementLocated(sortbyProduct)));
		String selectedOption = select.getFirstSelectedOption().getText().trim();
		Assert.assertEquals(selectedOption, "Newest Arrivals","Newest Arrivals not Selected");
		
		List<WebElement> products =Hooks.wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(productTitle));
		Assert.assertTrue(products.size() > 0, "No product displayed after sorting!");
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
