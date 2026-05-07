package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent {

	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver) {
		super(driver);
		//intialization construction building so that it will get execute before everything runs
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	//	WebElement userEmail=driver.findElement(By.id("userEmail"));
	//pagefactory this is to reduce the syntax of webelement initialization
	@FindBy(css=".mb-3")
	List<WebElement> products; 
	By productsby=By.cssSelector(".mb-3");
	By addToCart=By.cssSelector(".card-body button:last-of-type");
	By toastMessage=By.cssSelector("#toast-container");
	public List<WebElement> getProductList() {
		waitForElementToAppear(productsby);
		return products;
	}
	public WebElement getProductByName(String productname) {
		WebElement prod=getProductList().stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(productname)).findFirst().orElse(null);
		return prod;
		
	}
	
	public void addProductToCart(String productname) {
		WebElement prod=getProductByName(productname);
		prod.findElement(addToCart).click();
		waitForElementToAppear(toastMessage);
	}
	
	
	

}
