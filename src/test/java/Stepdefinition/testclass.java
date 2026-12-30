package Stepdefinition;

import Pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class testclass {
	LoginPage login = new LoginPage();

	@Given("user launches Amazon Page")
	public void user_launches_amazonpage() {
		login.isHomepageisDisplayed();
	}

	@When("user search for {string}")
	public void user_search_for(String ProductName) {
		login.searchproduct(ProductName);
	}

	@Then("user should see search result for {string}")
	public void user_should_see_searchresult(String ProductName) {
		login.verifySearchResult(ProductName);
	}

	@Then("search box should contain the entered value {string}")
	public void search_box_contain_entered_value(String expectedvalue) {
		login.verifySearchboxValue(expectedvalue);
	}

	@And("user filters search result by HP brand")
	public void hp_filter() {
		login.hpbrandlap();
	}

	@Then("only HP products should be displayed")
	public void only_hp_product() {
		login.verifyhplaptop();
	}

	@When("user sorts search result by Price Low and High")
	public void sort_low_high() {
		login.sortbylowandhigh();
	}

	@Then("product should be sorted from low to high price")
	public void product_sort_low_high() {
		login.verifyprice();
	}

	@And("user clicks on the first product and swich to the new tab")
	public void user_click_first_product_swich() {
		login.Swichtab();
	}

	@And("user clicks on ADD to cart button")
	public void add_to_cart() {
		login.clickAddtocart();
	}

	@And("user sorts search result by Price High and Low")
	public void price_high_to_low() {
		login.sorthighlow();

	}

	@Then("product should be sorted from high to low price")
	public void price_sort_highto_low() {
		login.verifyPriceDecending();
	}

	@And("user sorts search result by Newest Arrivals")
	public void search_newest_arrivals() {
		login.sortNewArrivals();
	}

	@Then("Newest Arrivals option should be applied and Product Refreshed")
	public void newest_arrivals_options() {
		login.verifyNewsetArivals();
	}

}
