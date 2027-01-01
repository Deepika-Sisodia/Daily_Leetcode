-- Last updated: 1/1/2027, 7:57:24 PM
# Write your MySQL query statement below
SELECT name AS Customers
FROM Customers 
WHERE id NOT IN (
    SELECT customerId
    FROM Orders
);