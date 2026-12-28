# Write your MySQL query statement below

select product_id, new_price as price from Products
where (product_id ,change_date) IN
(
    select product_id, max(change_date) from Products
    where change_date <= '2019-08-16' 
    group by product_id
)
--  2          | 50        | 2019-08-14
--  1          | 35        | 2019-08-16 
union

select product_id, 10 as price from Products
where (product_id) not in
(select product_id from products where change_date <= '2019-08-16'
group by product_id
)