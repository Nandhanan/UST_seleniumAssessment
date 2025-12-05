package steps;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObject.truckvalid_page;

public class truckValid_steps {
	
    WebDriver driver=new EdgeDriver();
	
	truckvalid_page auto=new truckvalid_page(driver);
	
	
	@Given("user in truck page")
	public void user_in_truck_page() {

     auto.automobile();
     
		
	}
	
	@When("user enter the truck vehicle detailes")
	public void user_enter_the_truck_vehicle_detailes() {

		
		auto.vehicledata("BMW", "12", "12/02/2025", "4", "Petrol", "10000", "200");

	}
	
	@When("truck insurent data")
	public void truck_insurent_data() {

        auto.insurendata("Firstname", "Lastname", "12/09/2004", "Afghanistan", "12345", "Employee");
		
	}
	
	@When("truck product data")
	public void truck_product_data() {
	   
		auto.productdata("01/23/2026", "3.000.000,00", "Super Bonus", "No Coverage", "No");
		
		
	}
	
	@Then("user navicated from truck to price")
	public void user_navicated_from_truck_to_price() {
	    
		driver.quit();
		
	}



}
