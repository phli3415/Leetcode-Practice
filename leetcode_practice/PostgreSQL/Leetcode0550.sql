WITH first_login AS (
    SELECT player_id, MIN(event_date) AS first_day
    FROM Activity
    GROUP BY player_id
)
SELECT ROUND(COUNT(*)::numeric / (SELECT COUNT(*) FROM first_login), 2) AS fraction
FROM first_login f
JOIN Activity a ON a.player_id = f.player_id
               AND a.event_date = f.first_day + 1;