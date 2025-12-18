There is separate sanity suite xml file for the execution of each of the given Test scenarios

login_sanity_suite.xml
sort_sanity_suite.xml
product_details_sanity.xml
cart_sanity_suite.xml
checkout_info_sanity_suite.xml
checkout_overview_sanity_suite.xml
checkout_complete_sanity_suite.xml


Also, A separate Test File has been created for each of the tests
LoginTest
ProductSortTest
ProductListingDetailsTest
CartTest
CheckoutInformationTest
CheckoutOverviewTest
CheckoutCompleteTest


--------------------------------------------
Assignment | Xml File Name | Java Test Class
--------------------------------------------

Verify the login functionality using standard_user and locked_out_user. Username and password should be pulled from property file | login_sanity_suite.xml | LoginTest

Verify all the 4 sorting options in product listing page | sort_sanity_suite.xml | ProductSortTest

Verify the product name, description and price in the product listing page is same as that in product page.Select 3 products randomly during run time so that different products will be selected each and every time the script is executed | product_details_sanity.xml | ProductListingDetailsTest

Verify Add to Cart functionality and remove from cart functionality(Add the above 3 products and remove 1) | cart_sanity_suite.xml | CartTest

Verify the fields in "Checkout: Your Information" page | checkout_info_sanity_suite.xml | CheckoutInformationTest

Verify the products in "Checkout: Overview" page. Verify the Item total, tax(8%) and Total. | checkout_overview_sanity_suite.xml |CheckoutOverviewTest

Verify "Checkout: Complete!" page and Back to Home | checkout_complete_sanity_suite.xml | CheckoutCompleteTest



