# Write your MySQL query statement below

select employee_id , department_id from employee where primary_flag = 'y'
group by employee_id    -- returns where primary_flag is y
union
select employee_id , department_id from employee
group by employee_id
having count(employee_id) = 1;      -- returns if there is only one row of employee