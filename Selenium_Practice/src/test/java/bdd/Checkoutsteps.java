package bdd;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import Nykaa.nykaapages.HomePage;
import Nykaa.nykaapages.ProductPage;
import Nykaa.nykaapages.ProductViewPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Checkoutsteps
{
    public final World world;

    public Checkoutsteps(World world) {
        this.world = world;
    }

    @Given("Home page is open")
    void ihome()
    {
        world.homepage = new HomePage(world.driver);
        world.homepage.gotoHome();
        assertTrue(world.driver.getCurrentUrl().contains("www.nykaafashion.com"));
        assertEquals("Nykaa Fashion", world.homepage.HomeTitle());
    }

    @When( "I search for {string}")
    void isearch(String query)
    {

        world.homepage.SearchBar(query);
    }

    @When("I went to product page")
    void iproduct()
    {
        world.productpage = new ProductPage(world.driver);
        world.productpage.productHeading();

    }

    @When("I clicked on first product")
    void iclick()
    {

        world.productpage.productClick();

    }

    @Then("product display page opened")
    void iproductDisplay()
    {
        world.productviewpage = new ProductViewPage(world.driver);
        world.productviewpage.cardHeading();
        assertTrue(world.driver.getCurrentUrl().contains("/p"));

    }

    @When("I added product to cart")
    void icart()
    {
        world.productviewpage.addTocart();
    }

    @When("I opened cart bag")
    void icarbag()
    {
        world.productviewpage.productButton();
    }


}