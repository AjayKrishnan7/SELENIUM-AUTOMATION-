    package selenide.test;

    import com.codeborne.selenide.ElementsCollection;
    import org.junit.jupiter.api.BeforeAll;
    import org.junit.jupiter.api.DisplayName;
    import org.junit.jupiter.api.Test;
    import selenide.pages.SelenideCatalogPage;
    import selenide.support.SelenideTestConfig;

    import static com.codeborne.selenide.CollectionCondition.*;
    import static com.codeborne.selenide.Condition.text;
    import static com.codeborne.selenide.Selenide.$$;
    import static com.codeborne.selenide.Selenide.open;
    import static selenide.support.SelenideTestConfig.apply;

    public class SelenideCatalogTest {

        @BeforeAll
        static void setup()
        {
            SelenideTestConfig.apply();
        }


        @Test
        @DisplayName("Search For Headphones")
        void SearchForHeadphones()
        {
            open("/catalog",SelenideCatalogPage.class)
                    .searchFor("headphones").results().shouldHave(sizeGreaterThan(0));

        }

        @Test
        void searchproducts(){
            open("/catalog",SelenideCatalogPage.class)
                    .searchFor("Running Shoes").productTitles().shouldHave(size(1));
        }
        @Test
        void searchp(){
            open("/catalog",SelenideCatalogPage.class)
                    .searchFor("Running Shoes").productTitles().filterBy(text("Running Shoes")).shouldHave(size(1));
        }

        @Test
        @DisplayName("Showing Empty count")
        void emptyCount()
        {
            open("/catalog",SelenideCatalogPage.class)
                    .searchFor("abcd").count().shouldHave(text("Showing 0 products"));
        }

//        @Test
//        @DisplayName("Open first item")
//        void firstItem(){
//            open("/catalog", SelenideCatalogPage.class)
//            .searchFor("headphones")
//                    .results().shouldHave(sizeGreaterThan(0)).openItem().
//            $("[data-test='detail-name']").shouldHave(text("Headphones"));
//        }


    }
