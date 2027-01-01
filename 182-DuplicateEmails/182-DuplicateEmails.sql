-- Last updated: 1/1/2027, 7:57:31 PM
# Write your MySQL query statement below
SELECT email FROM Person GROUP BY email HAVING COUNT(email)>1;