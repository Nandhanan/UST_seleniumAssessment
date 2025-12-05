package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class truckvalid_page {

	

	public static WebDriver driver;
	
	

	
	 public truckvalid_page(WebDriver driver2) {
		// TODO Auto-generated constructor stub
		 this.driver=driver;
	}


	 public void automobile() {
		 driver.get("https://sampleapp.tricentis.com/101/");
		 driver.findElement(By.linkText("Automobile")).click();
	 }
	 
	 
	 public void vehicledata(String make, String per,String DoM,String seat,String fuel,String price, String milage) {
		  
		 driver.findElement(By.id("make")).sendKeys(make);
		 driver.findElement(By.id("engineperformance")).sendKeys(per);
		 driver.findElement(By.id("dateofmanufacture")).sendKeys(DoM);
		 driver.findElement(By.id("numberofseats")).sendKeys(seat);
		 driver.findElement(By.id("fuel")).sendKeys(fuel);
		 driver.findElement(By.id("listprice")).sendKeys(price);
		 driver.findElement(By.id("annualmileage")).sendKeys(milage);
		 driver.findElement(By.id("nextenterinsurantdata")).click();;	 
	 }

	 
	 public void insurendata(String fname,String lname,String DoB,String coun,String zip,String Occupation) {
		 
	    driver.findElement(By.id("firstname")).sendKeys(fname);
	    driver.findElement(By.id("lastname")).sendKeys(lname);
	    driver.findElement(By.id("birthdate")).sendKeys(DoB);
	    driver.findElement(By.id("country")).sendKeys(coun);
	    driver.findElement(By.id("zipcode")).sendKeys(zip);
	    driver.findElement(By.id("occupation")).sendKeys(Occupation);
	    driver.findElement(By.xpath("//span[@class='ideal-check']")).click();
	    driver.findElement(By.id("nextenterproductdata")).click();
	    
	 
	 }
	 
	 public void productdata(String sdate,String sum,String rating,String damage,String car) {
		
		 driver.findElement(By.id("startdate")).sendKeys(sdate);
		 driver.findElement(By.id("insurancesum")).sendKeys(sum);
		 driver.findElement(By.id("meritrating")).sendKeys(rating);
		 driver.findElement(By.id("damageinsurance")).sendKeys(damage);
		 driver.findElement(By.xpath("//*[@id=\"insurance-form\"]/div/section[3]/div[5]/p/label[1]/span")).click();
		 driver.findElement(By.id("courtesycar")).sendKeys(car);
		 driver.findElement(By.id("nextselectpriceoption")).click();
		 
	 }
}
