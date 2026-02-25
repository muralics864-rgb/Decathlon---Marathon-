package marathon;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/*1. Launch the browser and navigate to https://www.decathlon.in/
2. Verify the Decathlon homepage is displayed
3. Click on the Search box
4. Enter the product name “Shoes”
5. Press Enter or select a suggestion from the dropdown
6. Click on the Sport filter dropdown
7. Select Running from the Sport dropdown
8. Click on the Gender filter dropdown
9. Select Men
10. Click on the Sort By dropdown and choose 'Highest Discount'
11. From the filtered results, click on the first available product
12. Click on the Add to Cart button
13. Verify that the product is successfully added to the cart*/

public class Decathlon {

	public static void main(String[] args) throws InterruptedException {

		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--incognito");
		ChromeDriver driver = new ChromeDriver(opt);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(35));

		driver.manage().window().maximize();

		driver.get("https://www.decathlon.in/");

		driver.findElement(By.xpath("//span[normalize-space()='Search for']")).click();
		// Enter the product name “Shoes”
		driver.findElement(By.xpath("//span[normalize-space()='Search for']/preceding::input")).sendKeys("Shoes",
				Keys.ENTER);

		// Click on the Sport filter dropdown
		driver.findElement(By.xpath("//span[contains(text(),'Sport shoes ')]")).click();

		// Select Running from the Sport dropdown
		driver.findElement(By.xpath("//span[contains(text(),'Running')]")).click();

		// Click on the Gender filter dropdown
		driver.findElement(By.xpath("//span[contains(text(),'Men ')]")).click();

		// Click on the Sort By dropdown and choose 'Highest Discount'
		driver.findElement(By.xpath("//span[contains(text(),'Most Relevant')]")).click();

		// From the filtered results, click on the first available product
		driver.findElement(By.xpath("//a[text()='Highest Discount']")).click();

		// Selecting the first product
		driver.findElement(By.xpath("//span[@class='text-14 lg:text-16 font-semibold']")).click();

		// Selecting size
		driver.findElement(By.xpath("//div[contains(text(),'8.5')]")).click();

		// Add to cart
		Thread.sleep(5000);
		WebElement clickBelow = driver.findElement(By.xpath("//span[text()='ADD TO CART']"));
		driver.executeScript("arguments[0].click();", clickBelow);

		String cart = driver.findElement(By.xpath("//a[@aria-label='cart']/div/div/div")).getText();

		int cartNumber = Integer.parseInt(cart);

		if (cartNumber > 0) {
			System.out.println("Total " + cartNumber + " in the cart");

		} else {
			System.out.println("No products added in the car");
		}

	}

}
