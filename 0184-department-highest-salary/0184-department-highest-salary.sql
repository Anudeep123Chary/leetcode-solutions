# Write your MySQL query statement below
with emp_info as
(
    select d.name as Department, e.name as Employee, e.salary as Salary, max(e.Salary) over(partition by d.name) as max_salary

    from Employee e
    join Department d
    on e.departmentId = d.id
)
select Department, Employee, Salary
from emp_info
where Salary = max_salary;