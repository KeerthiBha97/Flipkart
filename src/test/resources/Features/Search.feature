@Search
Feature: Search the Laptop

Scenario:List out the laptops
Given user is logged in "https://www.flipkart.com/"
When Enter the product in the search box
And List all Laptop name 
And List all Laptop price
And Select Laptop
And Click on Addtocart
Then Validate the URL
