package steps;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.automobileValid_page;

public class automobilevalid_steps {
	
	WebDriver driver=new EdgeDriver();
	
	automobileValid_page auto=new automobileValid_page(driver);
	
	
	@Given("user in automobile page")
	public void user_in_automobile_page() {

     auto.automobile();
     
		
	}
	
	@When("user enter the Automobile vehicle detailes")
	public void user_enter_the_Automobile_vehicle_detailes() {

		
		auto.vehicledata("BMW", "12", "12/02/2025", "4", "Petrol", "10000", "200");

	}
	
	@When("Automobile insurent data")
	public void automobile_insurent_data() {

        auto.insurendata("Firstname", "Lastname", "12/09/2004", "Afghanistan", "12345", "Employee");
		
	}
	
	@When("Automobile product data")
	public void automobile_product_data() {
	   
		auto.productdata("01/23/2026", "3.000.000,00", "Super Bonus", "No Coverage", "No");
		
		
	}
	
	@Then("user navicated from Automobile to price")
	public void user_navicated_from_Automobile_to_price() {
	    
		driver.quit();
		
	}



}
