WITH daily AS (                      
    SELECT visited_on, SUM(amount) AS day_amount
    FROM Customer
    GROUP BY visited_on
),
win AS (                       
    SELECT visited_on,
           SUM(day_amount) OVER (ORDER BY visited_on
                                 ROWS BETWEEN 6 PRECEDING AND CURRENT ROW) AS amount,
           ROW_NUMBER()    OVER (ORDER BY visited_on) AS rn
    FROM daily
)
SELECT visited_on, amount, ROUND(amount / 7.0, 2) AS average_amount 
FROM win
WHERE rn >= 7
ORDER BY visited_on;