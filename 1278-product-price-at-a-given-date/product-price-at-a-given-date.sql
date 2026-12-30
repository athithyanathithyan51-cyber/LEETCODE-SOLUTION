select p.product_id , p.new_price as price  from Products p
 join 
(select product_id , MAX(change_date) as latest_date from Products where change_date <= "2019-08-16" group by product_id) as temp 
 on p.product_id = temp.product_id and p.change_date = temp.latest_date 

union

select  product_id , 10 as price  from Products where product_id not in (select product_id from Products where change_date <="2019-08-16")