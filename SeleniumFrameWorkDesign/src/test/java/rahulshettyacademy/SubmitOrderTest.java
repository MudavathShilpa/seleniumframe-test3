package rahulshettyacademy;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.pageobjects.Landingpage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class SubmitOrderTest {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		String productname="ZARA COAT 3";
       Landingpage landingpage=new Landingpage(driver);
       landingpage.goTo();
       landingpage.loginApplication("mshilpa@gmail.com", "Shilpa@123");
       ProductCatalogue productcatalogue=new ProductCatalogue(driver);
       List<WebElement>list=productcatalogue.getProductList();
       productcatalogue.addProductToCart(productname);
       productcatalogue.goToCartPage();
       
	}

}
