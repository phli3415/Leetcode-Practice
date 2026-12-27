-- Write your PostgreSQL query statement below


SELECT Department, Employee, Salary
    FROM(
        SELECT d.name AS Department, e.name AS Employee, e.salary AS Salary, 
            RANK() OVER(PARTITION BY d.name ORDER BY e.salary DESC) AS rk
            FROM Employee e JOIN Department d ON e.departmentId = d.id

    ) a
    WHERE rk = 1; 
