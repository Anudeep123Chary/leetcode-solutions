# Write your MySQL query statement below
select employee_id, department_id
from (
    select employee_id, department_id, primary_flag,
    count(*) over(partition by employee_id) as emp_count
    from Employee
) as t
where primary_flag = 'Y' or emp_count = 1;