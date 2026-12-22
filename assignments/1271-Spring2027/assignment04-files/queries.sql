
-- 1.  A query to retrieve the main attributes of each person (their
--     UUID, and last/first name)
SELECT 'Query 1: list people' AS message;

-- 2.  A query to retrieve the major fields for every person including
--     their email address(es)
SELECT 'Query 2: people with emails' AS message;

-- 3.  A query to get the email addresses of a specific person
SELECT 'Query 3: emails for one person' AS message;

-- 4.  A query to change the email address of a specific email record
SELECT 'Query 4: update an email' AS message;

-- 5.  A query (or series of queries) to remove a specific person record
SELECT 'Query 5: delete a person' AS message;

-- 6.  A query to get all the items on a specific sale record
SELECT 'Query 6: items on one sale' AS message;

-- 7.  A query to get all the items purchased by a specific customer
SELECT 'Query 7: items by customer' AS message;

-- 8.  A query to find the total number of sales for each customer
--     *even if they do not have any*
SELECT 'Query 8: sales per customer' AS message;

-- 9.  A query to find the total number of sales made by each
--     salesperson; do not include anyone who has zero sales
SELECT 'Query 9: sales per salesperson' AS message;

-- 10. A query to find the subtotal charge of all **new products**
--     purchased in each sale (hint: you can take an aggregate of a
--     mathematical expression). Do not include taxes.
SELECT 'Query 10: new product subtotals' AS message;

-- 11. A query to detect invalid data in a sale as follows. When a
--     customer purchases **new products** they buy a certain number of
--     units. It should not be the case that they buy (say) 20 widgets
--     and then another 30 widgets in two different records. Instead
--     there should be one record of 50.
--
--     Write a query to find and report any sale that includes multiple
--     records like this. If your database design prevents such a
--     situation, you should still write this query (but of course would
--     never expect any results).
SELECT 'Query 11: duplicate product lines' AS message;

-- 12. Write a query to detect a potential fraud where an employee is
--     using their employee discount to make gift card purchases in the
--     amount $250 or more
SELECT 'Query 12: gift card fraud' AS message;
