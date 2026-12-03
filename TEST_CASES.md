
## 1. Homepage / Navigation

### TC01 – Homepage loads with expected structure

* Precondition: Fresh browser session.
* Steps: Navigate to the homepage.
* Expected: Page title contains "Books to Scrape"; category sidebar is displayed

### TC02 – Category navigation filters correctly

* Precondition: On homepage.
* Steps: Click a category link from the sidebar (e.g., "Travel").
* Expected: Text header matches the selected category name

## 2. Book page

### TC03 – Selecting particular book loads accordingly

* Precondition: On homepage.
* Steps: Click a book “The Vacationers” from the Fiction category
* Expected: Title book matches the selected book

## 3. Pagination

### TC04 – Next page shows distinct books

* Precondition: On homepage, page 1.
* Steps: The user selects the button “Next page”
* Expected: Second page successfully loads

### TC05 – Next button absent on last page

* Precondition: Determine the total number of pages dynamically (read it from the pagination text on page 1 rather than hardcoding).
* Steps: Navigate to the final results page.
* Expected: "Next" control is not present in the pagination section.

## 4. Data Integrity — Price

### TC06 – Price is displayed correctly for a book

* Precondition: On homepage.
* Steps: For a book, read the displayed price.
* Expected: The price is non-empty, prefixed with the correct currency symbol

## 5. Product Detail Page

### TC07 – Product information table contains complete data

* Precondition: On any product detail page.
* Steps: Read the product information table.
* Expected: The table contains UPC, Product Type, Price (excl. tax), Price (incl. tax), Tax, Availability and Number of reviews, and every corresponding value is non-empty.
