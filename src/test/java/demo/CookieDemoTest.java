package demo;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.Set;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.openqa.selenium.Cookie;
public class CookieDemoTest {

	  private WebDriver driver; 
	   public void setup() {
		   driver = new ChromeDriver();
		   driver.manage().window().maximize();
			 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			 
	   }
			    @AfterMethod(alwaysRun = true) 
		
			    public void tearDown() { 
		
		        //if (driver != null) driver.quit(); 
		
		    }
	   
	   		 
			 @Test
			 
			 public void addAndDeleteCookies_demo() {
				 driver.get("https://the-internet.herokuapp.com/");
				 Cookie myCookie = new Cookie("TrainerCookie","Mohan123");
				 
				 
				 Cookie fetched= driver.manage().getCookieNamed("TrainerCookie");
			//	 System.out.println("My cookie name is : "fetched.getValue());
				 Assert.assertNotNull(fetched,"Cookie was NOT added!");
				 Assert.assertEquals(fetched.getValue(), "Mohan123","Cookie value mismatch!");
				 
				 
				 System.out.println("Added cookie: " + fetched);
				 
				 Set<Cookie> all = driver.manage().getCookies();
				 System.out.println("Total cookies now: " +all.size());
				 
				 for(Cookie c: all) {
					 System.out.println("Cookie -> " +c.getName() + " = " +c.getValue());
					 
				 }
				 driver.manage().deleteCookieNamed("trainerCookie");
				 
				 Cookie afterDelete = driver.manage().getCookieNamed("trainerCookie");
				 Assert.assertNull(afterDelete, "Cookie was Not deleted");
				 System.out.println("Deleted cookies");
			 }
	   }


