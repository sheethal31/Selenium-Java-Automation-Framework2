package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.asserts.Assertion;

import java.util.*;
import java.util.stream.Collectors;

public class ProductPage {
    WebDriver driver;

    public ProductPage(WebDriver driver){
        this.driver = driver;
    }

    String productName;
    String price ;
    String description;
    List<Integer> indexItemList;
    List<String> addedItemNames = new ArrayList<>();
    List<String> addedItemDescs = new ArrayList<>();
    List<Double> addedItemPrices = new ArrayList<>();

    By product =  By.xpath("//span[text()='Products']");
    By sortIcon = By.xpath("//select[@data-test='product-sort-container']");
    By productList = By.xpath("//div[@data-test='inventory-item']");
    By productNameList = By.xpath("//div[@data-test='inventory-item-name']");
    By productPriceList = By.xpath("//div[@data-test='inventory-item-price']");
    By productDescList =  By.xpath("//div[@data-test='inventory-item-desc']");
    By productNameLocator = By.xpath(".//div[@data-test='inventory-item-name']");
    By productPriceLocator = By.xpath(".//div[@data-test='inventory-item-price']");
    By productDescLocator = By.xpath(".//div[@data-test='inventory-item-desc']");
    By addToCartBtn = By.xpath(".//button[text()='Add to cart']");



    public void verifySuccessfulLoginNavigation(){
        String productPageTitle = driver.findElement(product).getText();
        Assert.assertEquals(productPageTitle,"Products");
    }

    // ---------------- SORTING -------------------------
    public void clickSortByNameAscending(){
        WebElement dropdownElement = driver.findElement(sortIcon);
        Select objSelect = new Select(dropdownElement);
        objSelect.selectByVisibleText("Name (A to Z)");
    }

    public void clickSortByNameDescending(){
        WebElement dropdownElement = driver.findElement(sortIcon);
        Select objSelect = new Select(dropdownElement);
        objSelect.selectByVisibleText("Name (Z to A)");
    }

    public void clickSortByPriceLowToHigh(){
        WebElement dropdownElement = driver.findElement(sortIcon);
        Select objSelect = new Select(dropdownElement);
        objSelect.selectByVisibleText("Price (low to high)");
    }

    public void clickSortByPriceHighToLow(){
        WebElement dropdownElement = driver.findElement(sortIcon);
        Select objSelect = new Select(dropdownElement);
        objSelect.selectByVisibleText("Price (high to low)");
    }

    // ---------------- SORT VERIFICATIONS ------------------------
    public void verifyNameAscSortedList() throws Exception{
        List<WebElement> elementsBeforeSort = driver.findElements(productNameList);
        List<String> originalList = elementsBeforeSort.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());

        // 2. Sort with Java
        List<String> expectedSortedList = new ArrayList<>(originalList);
        Collections.sort(expectedSortedList);

        // 3. Click on option to sort in UI
        clickSortByNameAscending();
        //Thread.sleep(1000);

        // 4. Get list of values after sorting
        List<WebElement> elementsAfter = driver.findElements(productNameList);
        List<String> uiSortedList = elementsAfter.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());


        // 5. Validate sorting
        Assert.assertEquals(uiSortedList, expectedSortedList, "Ascending sort failed!");
    }

    public void verifyNameDesSortedList() throws Exception{
        List<WebElement> elementsBeforeSort = driver.findElements(productNameList);

        // List<WebElement> elementsBefore = driver.findElements(By.xpath("//table/tbody/tr/td[1]"));
        List<String> originalList = elementsBeforeSort.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());

        // 2. Sort with Java
        List<String> expectedSortedList = new ArrayList<>(originalList);
        Collections.sort(expectedSortedList, Collections.reverseOrder());


        // 3. Click on option to sort in UI
        clickSortByNameDescending();
        //Thread.sleep(1000);

        // 4. Get list of values after sorting
        List<WebElement> elementsAfter = driver.findElements(productNameList);
        List<String> uiSortedList = elementsAfter.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());


        // 5. Validate sorting
        Assert.assertEquals(uiSortedList, expectedSortedList, "Descending sort failed!");
    }

    public void verifyPriceLowToHighSortedList() throws Exception{

        // 1. Get price list before sorting
        List<WebElement> elementsBeforeSort = driver.findElements(productPriceList);

        List<Double> originalList = elementsBeforeSort.stream()
                .map(e -> e.getText().replace("$", "").trim()) // remove currency symbol if any
                .map(Double::parseDouble)
                .collect(Collectors.toList());

        // 2. Java sorted list (ascending)
        List<Double> expectedSortedList = new ArrayList<>(originalList);
        Collections.sort(expectedSortedList); // ascending

        // 3. Click Price column to sort in UI
        clickSortByPriceLowToHigh();
        //Thread.sleep(1000);

        // 4. Read prices after UI sort
        List<WebElement> elementsAfter = driver.findElements(productPriceList);

        List<Double> uiSortedList = elementsAfter.stream()
                .map(e -> e.getText().replace("$", "").trim())
                .map(Double::parseDouble)
                .collect(Collectors.toList());

        // 5. Compare UI sorting with Java sorting
        Assert.assertEquals(uiSortedList, expectedSortedList, "Ascending price sort failed!");
    }

    public void verifyPriceHighToLowSortedList() throws Exception{


        // 1. Get price list before sorting
        List<WebElement> elementsBeforeSort = driver.findElements(productPriceList);

        List<Double> originalList = elementsBeforeSort.stream()
                .map(e -> e.getText().replace("$", "").trim()) // remove currency symbol if any
                .map(Double::parseDouble)
                .collect(Collectors.toList());

        // 2. Java sorted list (descending)
        List<Double> expectedSortedList = new ArrayList<>(originalList);
        Collections.sort(expectedSortedList , Collections.reverseOrder()); // ascending

        // 3. Click Price column to sort in UI
        clickSortByPriceHighToLow();
        //Thread.sleep(1000);

        // 4. Read prices after UI sort
        List<WebElement> elementsAfter = driver.findElements(productPriceList);

        List<Double> uiSortedList = elementsAfter.stream()
                .map(e -> e.getText().replace("$", "").trim())
                .map(Double::parseDouble)
                .collect(Collectors.toList());

        // 5. Compare UI sorting with Java sorting
        Assert.assertEquals(uiSortedList, expectedSortedList, "Descending price sort failed!");
    }

    // ---------------- PRODUCT SELECTION --------------------
    public void clickProduct(int index){

        WebElement item = driver.findElements(productList).get(index);
        productName = item.findElement(productNameLocator).getText();
        price = item.findElement(productPriceLocator).getText();
        description = item.findElement(productDescLocator).getText();
        item.findElement(productNameLocator).click();

    }
    public void verifyProductDetailsPage(){
        String productDetailsPageProductName = driver.findElement(productNameList).getText();
        String productDetailsPagePrice = driver.findElement(productPriceList).getText();
        String productDetailsPageDesc = driver.findElement(productDescList).getText();
        Assert.assertEquals(productName,productDetailsPageProductName, "product name assertion failed");
        Assert.assertEquals(price,productDetailsPagePrice, "price assertion failed");
        Assert.assertEquals(description,productDetailsPageDesc, "description assertion failed");
    }

    public void checkMultipleProductDetails() throws Exception{

        int itemCount = driver.findElements(productList).size();

        Random rand = new Random();

        //generate a set to store 3 unique random nos
        Set<Integer> randomIndexes = new HashSet<>();

        while(randomIndexes.size()<3){
           randomIndexes.add(rand.nextInt(itemCount));
        }

        //converting to list type
        List<Integer> indexList = new ArrayList<>(randomIndexes);


        for(int index : indexList){
            System.out.println("product "+index);
            //Thread.sleep(1000);
            clickProduct(index);
            //Thread.sleep(1000);
            verifyProductDetailsPage();
            //Thread.sleep(1000);
            driver.navigate().back();

        }

    }

    public void addToCart(int Index) throws Exception{

        WebElement item = driver.findElements(productList).get(Index);
        item.findElement(addToCartBtn).click();
        //Thread.sleep(1000);
        addedItemNames.add(item.findElement(productNameLocator).getText());
        //Thread.sleep(1000);
        addedItemDescs.add(item.findElement(productDescLocator).getText());
        double pricePerProduct =  Double.parseDouble(item.findElement(productPriceLocator).getText().replace("$","").trim());
        //Thread.sleep(1000);
        addedItemPrices.add(pricePerProduct);


    }

    public void addMultipleProductsToCart() throws Exception{

        int itemCount = driver.findElements(productList).size();

        Random rand = new Random();

        //generate a set to store 3 unique random nos
        Set<Integer> randomIndexes = new HashSet<>();

        while(randomIndexes.size()<3){
            randomIndexes.add(rand.nextInt(itemCount));
        }

        //converting to list type
        indexItemList = new ArrayList<>(randomIndexes);


        for(int index : indexItemList){
            System.out.println("product "+index);
            //Thread.sleep(1000);
            addToCart(index);

        }

    }

    public List<Integer> indexListOfMultiSelection(){
        return indexItemList;
    }

    public List<String> getProductNamesAdded(){
        return addedItemNames;
    }

    public List<String> getProduceDescAdded(){
        return addedItemDescs;
    }

    public List<Double> getProductPriceAdded(){
        return addedItemPrices;
    }



}
