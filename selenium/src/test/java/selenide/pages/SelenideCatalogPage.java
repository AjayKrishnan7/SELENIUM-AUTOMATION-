package selenide.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.conditions.Visible;

import static com.codeborne.selenide.CollectionCondition.*;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class SelenideCatalogPage {

    public static final SelenideElement SEARCH = $("#search-products");
    public static final SelenideElement COUNT = $("[data-test = 'catalog-result-count']");
    public static final ElementsCollection CARD = $$(".product-card");
    public static final ElementsCollection ROWS_TITLE = $$("[data-test='product-title']").shouldHave(texts("Running shoes","Travel Backpack","Noise Canceling Headphones"));


    public SelenideCatalogPage searchFor(String query)
    {

       SEARCH
               .shouldBe(visible)
               .clear();

       SEARCH .setValue(query)
               .pressEnter();

       return this;

    }

    public ElementsCollection results()
    {
        return CARD;
    }

    public ElementsCollection productTitles()
    {
        return ROWS_TITLE;
    }

    public SelenideElement count()
    {
        return COUNT;
    }


    public SelenideCatalogPage openItem(){
        $$(".product-card .button.primary").first().click();
        return this;
    }



}
