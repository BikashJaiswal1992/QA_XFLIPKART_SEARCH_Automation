package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.logging.Level;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

    static class ProductInfo {

    String title;
    String imageUrl;
    int reviews;

    ProductInfo(
        String title,
        String imageUrl,
        int reviews
    ) {
        this.title = title;
        this.imageUrl = imageUrl;
        this.reviews = reviews;
    }
}

    @Test
    public void testCase01() throws InterruptedException {
    System.out.println("Start Test case: testCase01");
    Wrappers wrappers = new Wrappers(driver);

    wrappers.navigateTo("https://www.flipkart.com/");
    wrappers.waitForSeconds(3);

    // Step 2: Close login popup if it appears
    try {
        List<WebElement> closeButtons = driver.findElements(
            By.xpath("//button[contains(text(),'✕')]")
        );

        if (!closeButtons.isEmpty()) {
            closeButtons.get(0).click();
            Thread.sleep(1000);
        }

    } catch (Exception e) {
        // Popup not displayed
    }

    // Step 3: Search for Washing Machine
    wrappers.sendKeysAndEnter(
    By.name("q"),
    "Washing Machine");

    wrappers.waitForSeconds(5);

    // Step 4: Sort by Popularity
    wrappers.javascriptClick(
    By.xpath(
        "//div[contains(@class,'WNv7PR') " +
        "and normalize-space()='Popularity']"
    )
);

    wrappers.waitForSeconds(5);

    System.out.println(
        "Sorted by Popularity successfully."
    );

    // Step 5: Find all rating elements
    List<WebElement> ratingElements = driver.findElements(
        By.cssSelector("div.MKiFS6")
    );

    int count = 0;

    System.out.println(
        "Number of rating elements found: "
        + ratingElements.size()
    );

    // Step 6: Check each rating
    for (WebElement ratingElement : ratingElements) {

        try {

            String ratingText =
                ratingElement.getText().trim();

            System.out.println(
                "Rating found: " + ratingText
            );

            if (!ratingText.isEmpty()) {

                double rating =
                    Double.parseDouble(ratingText);

                // Count ratings <= 4
                if (rating <= 4.0) {
                    count++;
                }
            }

        } catch (Exception e) {
            // Ignore invalid rating elements
        }
    }

    // Step 7: Print final count
    System.out.println(
        "Count of items with rating <= 4 stars: "
        + count
    );

    System.out.println(
        "End Test case: testCase01"
    );
}


    // =========================================================
    // TEST CASE 02
    // Search iPhone
    // Print title and discount > 17%
    // =========================================================

    @Test
    public void testCase02() throws InterruptedException {

    System.out.println("Start Test case: testCase02");

    Wrappers wrappers = new Wrappers(driver);

    wrappers.navigateTo("https://www.flipkart.com/");
    wrappers.waitForSeconds(3);

    // Step 2: Close login popup if it appears
    try {
        List<WebElement> closeButtons = driver.findElements(
            By.xpath("//button[contains(text(),'✕')]")
        );

        if (!closeButtons.isEmpty()) {
            closeButtons.get(0).click();
            Thread.sleep(1000);
        }

    } catch (Exception e) {
        // Popup not displayed
    }

    // Step 3: Search for iPhone
    wrappers.sendKeysAndEnter(
    By.name("q"),
    "iPhone"
);

wrappers.waitForSeconds(5);

    System.out.println("iPhone search completed.");

    // Step 4: Find all discount elements
    List<WebElement> discountElements = driver.findElements(
        By.xpath(
            "//span[contains(normalize-space(),'% off')]"
        )
    );

    System.out.println(
        "Discount elements found: "
        + discountElements.size()
    );

    int count = 0;

    // Step 5: Process every discount
    for (WebElement discountElement : discountElements) {

        try {

            String discountText =
                discountElement.getText().trim();

            System.out.println(
                "Discount found: " + discountText
            );

            // Extract number from "25% off"
            String discountNumber =
                discountText.replaceAll("[^0-9]", "");

            if (discountNumber.isEmpty()) {
                continue;
            }

            int discount =
                Integer.parseInt(discountNumber);

            // Only items with discount > 17%
            if (discount > 17) {

                // Find the product container
                WebElement product = discountElement.findElement(
                    By.xpath(
                        "./ancestor::div[contains(@class,'_1AtVbE')][1]"
                    )
                );

                // Find product title
                String title = "";

                List<WebElement> titleElements =
                    product.findElements(
                        By.xpath(".//a[@title]")
                    );

                if (!titleElements.isEmpty()) {

                    title = titleElements.get(0)
                        .getAttribute("title");

                } else {

                    // Fallback: look for any link
                    List<WebElement> links =
                        product.findElements(
                            By.xpath(".//a")
                        );

                    if (!links.isEmpty()) {
                        title = links.get(0).getText();
                    }
                }

                // Print result
                System.out.println(
                    "Title: " + title
                    + " | Discount: " + discount + "%"
                );

                count++;
            }

        } catch (Exception e) {

            System.out.println(
                "Could not process discount element: "
                + e.getMessage()
            );
        }
    }

    System.out.println(
        "Total items with discount greater than 17%: "
        + count
    );

    System.out.println("End Test case: testCase02");
}

    @Test
    public void testCase03() throws InterruptedException {

    System.out.println("Start Test case: testCase03");

    Wrappers wrappers = new Wrappers(driver);

    wrappers.navigateTo("https://www.flipkart.com/");
    wrappers.waitForSeconds(3);

    // Step 2: Close login popup if present
    try {
        List<WebElement> closeButtons = driver.findElements(
            By.xpath("//button[contains(text(),'✕')]")
        );

        if (!closeButtons.isEmpty()) {
            closeButtons.get(0).click();
            Thread.sleep(1000);
        }
    } catch (Exception e) {
        // Popup not displayed
    }

    // Step 3: Search Coffee Mug
    wrappers.sendKeysAndEnter(
    By.name("q"),
    "Coffee Mug"
);

    wrappers.waitForSeconds(5);

    System.out.println("Coffee Mug search completed.");

    // Step 4: Select 4★ & above
    wrappers.javascriptClick(
    By.xpath(
        "//label[contains(@class,'BMOCJ3')]" +
        "[.//input[contains(@class,'UXWKAE')]]" +
        "[.//div[contains(@class,'buvtMR')]]"
    )
);

    wrappers.waitForSeconds(5);

    System.out.println("Selected 4 Stars & Above.");

    // Step 5: Find review counts
    List<WebElement> reviewElements = driver.findElements(
        By.cssSelector("span.PvbNMB")
    );

    System.out.println(
        "Review count elements found: " +
        reviewElements.size()
    );

    List<ProductInfo> productList = new ArrayList<>();

    // Step 6: Process each review count
    for (WebElement reviewElement : reviewElements) {

        try {

            String reviewText =
                reviewElement.getText().trim();

            // Example: (24)
            String reviewNumber =
                reviewText.replaceAll("[^0-9]", "");

            if (reviewNumber.isEmpty()) {
                continue;
            }

            int reviews =
                Integer.parseInt(reviewNumber);

            // ------------------------------------------
            // Find a suitable product container.
            // We move upwards from the review element.
            // ------------------------------------------

            WebElement product = null;

            for (int level = 1; level <= 8; level++) {

                try {

                    String xpath = "./ancestor::div[" +
                        level + "]";

                    WebElement candidate =
                        reviewElement.findElement(
                            By.xpath(xpath)
                        );

                    List<WebElement> imgs =
                        candidate.findElements(
                            By.tagName("img")
                        );

                    List<WebElement> links =
                        candidate.findElements(
                            By.tagName("a")
                        );

                    if (!imgs.isEmpty() &&
                        !links.isEmpty()) {

                        product = candidate;
                        break;
                    }

                } catch (Exception e) {
                    // Continue searching parent
                }
            }

            if (product == null) {
                continue;
            }

            // ------------------------------------------
            // Get title
            // ------------------------------------------

            String title = "";

            List<WebElement> titleLinks =
                product.findElements(
                    By.xpath(".//a[@title]")
                );

            if (!titleLinks.isEmpty()) {

                title =
                    titleLinks.get(0)
                        .getAttribute("title")
                        .trim();

            } else {

                List<WebElement> links =
                    product.findElements(
                        By.tagName("a")
                    );

                for (WebElement link : links) {

                    String text =
                        link.getText().trim();

                    if (!text.isEmpty()) {
                        title = text;
                        break;
                    }
                }
            }

            // ------------------------------------------
            // Get image URL
            // ------------------------------------------

            String imageUrl = "";

            List<WebElement> images =
                product.findElements(
                    By.tagName("img")
                );

            if (!images.isEmpty()) {

                WebElement image = images.get(0);

                imageUrl =
                    image.getAttribute("src");

                if (imageUrl == null ||
                    imageUrl.isEmpty()) {

                    imageUrl =
                        image.getAttribute("data-src");
                }
            }

            // ------------------------------------------
            // Store product
            // ------------------------------------------

            if (!title.isEmpty()) {

                productList.add(
                    new ProductInfo(
                        title,
                        imageUrl,
                        reviews
                    )
                );

                System.out.println(
                    "Found product: " + title +
                    " | Reviews: " + reviews
                );
            }

        } catch (Exception e) {

            System.out.println(
                "Error processing review: " +
                e.getMessage()
            );
        }
    }

    // Step 7: Sort by highest reviews
    Collections.sort(
        productList,
        new Comparator<ProductInfo>() {

            @Override
            public int compare(
                ProductInfo p1,
                ProductInfo p2
            ) {
                return Integer.compare(
                    p2.reviews,
                    p1.reviews
                );
            }
        }
    );

    // Step 8: Print top 5
    int limit =
        Math.min(5, productList.size());

    System.out.println();
    System.out.println(
        "===== TOP 5 ITEMS WITH HIGHEST REVIEWS ====="
    );

    for (int i = 0; i < limit; i++) {

        ProductInfo product =
            productList.get(i);

        System.out.println(
            "Title: " + product.title
        );

        System.out.println(
            "Image URL: " + product.imageUrl
        );

        System.out.println(
            "Reviews: " + product.reviews
        );

        System.out.println(
            "------------------------------------------"
        );
    }

    System.out.println(
        "End Test case: testCase03"
    );
}
     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}