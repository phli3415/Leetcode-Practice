-- Write your PostgreSQL query statement below
SELECT ConsecutiveNums FROM
(SELECT DISTINCT num AS ConsecutiveNums, LAG(num) OVER() AS prev, LEAD(num) OVER() AS _next
    FROM Logs) a
WHERE prev = ConsecutiveNums AND _next = ConsecutiveNums;